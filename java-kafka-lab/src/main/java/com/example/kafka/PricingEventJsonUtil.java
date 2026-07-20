package com.example.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PricingEventJsonUtil {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private PricingEventJsonUtil() {
    }

    public static String toJson(PricingEvent event) throws JsonProcessingException {
        return OBJECT_MAPPER.writeValueAsString(event);
    }

    public static PricingEvent fromJson(String json) throws JsonProcessingException {
        return OBJECT_MAPPER.readValue(json, PricingEvent.class);
    }
}
