package com.example.springkafka.service;

import com.example.springkafka.model.ApiResponse;
import com.example.springkafka.model.PricingEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@Service
public class LivePricingFeedSimulatorService {
    private static final Logger logger = LoggerFactory.getLogger(LivePricingFeedSimulatorService.class);

    private final PricingEventProducerService producerService;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private final Random random = new Random();
    private final List<String> securities = List.of("AAPL", "MSFT", "GOOGL", "AMZN", "IBM", "JPM", "BTCUSDT");

    @Value("${app.kafka.topic-name}")
    private String topicName;

    private volatile boolean running = false;
    private ScheduledFuture<?> scheduledTask;

    public LivePricingFeedSimulatorService(PricingEventProducerService producerService) {
        this.producerService = producerService;
    }

    public ApiResponse startSimulator() {
        if (running) {
            return new ApiResponse("INFO", "Live feed simulator is already running.");
        }

        running = true;
        scheduledTask = scheduler.scheduleAtFixedRate(this::publishOneEvent, 3, 3, TimeUnit.SECONDS);
        logger.info("Live feed simulator started. Events will be published every 3 seconds.");
        return new ApiResponse("SUCCESS", "Live feed simulator started.");
    }

    public ApiResponse stopSimulator() {
        if (!running) {
            return new ApiResponse("INFO", "Live feed simulator is not currently running.");
        }

        running = false;
        if (scheduledTask != null) {
            scheduledTask.cancel(false);
        }
        logger.info("Live feed simulator stopped.");
        return new ApiResponse("SUCCESS", "Live feed simulator stopped.");
    }

    public boolean isRunning() {
        return running;
    }

    public ApiResponse publishOneEvent() {
        PricingEvent event = createRandomEvent();
        logger.info("Live simulator generated pricing event: sourceSystem={}, securityId={}, price={}",
                event.getSourceSystem(), event.getSecurityId(), event.getPrice());

        logger.info("Publishing live simulator event to Kafka topic {}", topicName);
        ApiResponse response = producerService.publishEvent(event);

        if (response != null) {
            logger.info("Live simulator publish response: {}", response.getMessage());
        }

        return response != null ? response : new ApiResponse("SUCCESS", "Event published");
    }

    private PricingEvent createRandomEvent() {
        String sourceSystem = random.nextBoolean() ? "PRISYM" : "GPWS";
        String securityId = securities.get(random.nextInt(securities.size()));
        BigDecimal price = BigDecimal.valueOf(50 + (random.nextDouble() * 1000))
                .setScale(2, RoundingMode.HALF_UP);
        String timestamp = Instant.now().toString();

        return new PricingEvent(
                sourceSystem,
                securityId,
                price,
                "USD",
                "INTRADAY",
                "LONG",
                timestamp
        );
    }
}
