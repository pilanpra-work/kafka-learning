package com.example.springkafka.controller;

import com.example.springkafka.model.ApiResponse;
import com.example.springkafka.model.PricingEvent;
import com.example.springkafka.service.PricingEventProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/pricing-events")
public class PricingEventController {

    private final PricingEventProducerService producerService;

    public PricingEventController(PricingEventProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish")
    public ResponseEntity<?> publishPricingEvent(@RequestBody PricingEvent event) {
        List<String> validationErrors = validateEvent(event);
        if (!validationErrors.isEmpty()) {
            return ResponseEntity.badRequest().body(new ApiResponse("ERROR", String.join("; ", validationErrors)));
        }

        ApiResponse response = producerService.publishEvent(event);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/sample/prisym")
    public ResponseEntity<ApiResponse> publishPrisymSample() {
        PricingEvent event = new PricingEvent(
                "PRISYM",
                "AAPL",
                new BigDecimal("212.45"),
                "USD",
                "MARKET_CLOSE",
                "LONG",
                "2026-07-17T14:05:00"
        );
        return ResponseEntity.ok(producerService.publishEvent(event));
    }

    @PostMapping("/sample/gpws")
    public ResponseEntity<ApiResponse> publishGpwsSample() {
        PricingEvent event = new PricingEvent(
                "GPWS",
                "MSFT",
                new BigDecimal("498.10"),
                "USD",
                "INTRADAY",
                "LONG",
                "2026-07-17T14:06:00"
        );
        return ResponseEntity.ok(producerService.publishEvent(event));
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse> health() {
        return ResponseEntity.ok(new ApiResponse("SUCCESS", "Spring Boot Kafka lab is running"));
    }

    private List<String> validateEvent(PricingEvent event) {
        if (event == null) {
            return List.of("Request body must not be empty");
        }

        if (event.getSourceSystem() == null || (!"PRISYM".equals(event.getSourceSystem()) && !"GPWS".equals(event.getSourceSystem()))) {
            return List.of("sourceSystem must be PRISYM or GPWS");
        }

        if (event.getSecurityId() == null || event.getSecurityId().isBlank()) {
            return List.of("securityId must not be blank");
        }

        if (event.getPrice() == null || event.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            return List.of("price must be greater than zero");
        }

        if (event.getCurrency() == null || event.getCurrency().isBlank()) {
            return List.of("currency must not be blank");
        }

        if (event.getEventTimestamp() == null || event.getEventTimestamp().isBlank()) {
            return List.of("eventTimestamp must not be blank");
        }

        return List.of();
    }
}
