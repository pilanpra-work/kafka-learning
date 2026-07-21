package com.example.springkafka.service;

import com.example.springkafka.model.ApiResponse;
import com.example.springkafka.model.PricingEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PricingEventProducerService {
    private static final Logger logger = LoggerFactory.getLogger(PricingEventProducerService.class);

    @Value("${app.kafka.topic-name}")
    private String topicName;

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    public PricingEventProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public ApiResponse publishEvent(PricingEvent event) {
        logger.info("Publishing pricing event to Kafka topic {}", topicName);
        logger.info("Source system: {}", event.getSourceSystem());
        logger.info("Security ID: {}", event.getSecurityId());

        try {
            String jsonPayload = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(topicName, event.getSecurityId(), jsonPayload);
            logger.info("Pricing event published successfully. Payload: {}", jsonPayload);
        } catch (JsonProcessingException e) {
            logger.error("Failed to serialize pricing event to JSON", e);
            return new ApiResponse("ERROR", "Failed to serialize pricing event");
        }

        return new ApiResponse("SUCCESS", "Pricing event published to Kafka topic " + topicName);
    }
}
