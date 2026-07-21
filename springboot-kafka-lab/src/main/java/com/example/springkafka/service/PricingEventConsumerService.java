package com.example.springkafka.service;

import com.example.springkafka.model.PricingEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PricingEventConsumerService {
    private static final Logger logger = LoggerFactory.getLogger(PricingEventConsumerService.class);

    private final CdpPersistenceService persistenceService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public PricingEventConsumerService(CdpPersistenceService persistenceService) {
        this.persistenceService = persistenceService;
    }

    @KafkaListener(topics = "${app.kafka.topic-name}", groupId = "${spring.kafka.consumer.group-id}", containerFactory = "kafkaListenerContainerFactory")
    public void consume(String message) {
        logger.info("CDP consumer received raw message from Kafka: {}", message);

        try {
            PricingEvent event = objectMapper.readValue(message, PricingEvent.class);
            logger.info("CDP consumer received pricing event from Kafka");
            logger.info("sourceSystem: {}", event.getSourceSystem());
            logger.info("securityId: {}", event.getSecurityId());
            logger.info("price: {}", event.getPrice());
            logger.info("currency: {}", event.getCurrency());
            logger.info("priceType: {}", event.getPriceType());
            logger.info("longShortIndicator: {}", event.getLongShortIndicator());
            logger.info("eventTimestamp: {}", event.getEventTimestamp());
            logger.info("Parsed event: {}", event);

            persistenceService.saveConsumedEvent(event);
            logger.info("Stored consumed event in PostgreSQL table cdp_pricing_event");
        } catch (JsonProcessingException e) {
            logger.warn("Skipping non-JSON or malformed message: {}", message);
        }
    }
}
