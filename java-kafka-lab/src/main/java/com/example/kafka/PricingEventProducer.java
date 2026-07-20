package com.example.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;

import java.math.BigDecimal;
import java.util.Properties;
import java.util.concurrent.ExecutionException;

public class PricingEventProducer {
    private static final String TOPIC = "pricing-events";

    public static void main(String[] args) throws Exception {
        System.out.println("Starting Kafka producer for pricing events...");

        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.put(ProducerConfig.ACKS_CONFIG, "all");

        try (KafkaProducer<String, String> producer = new KafkaProducer<>(props)) {
            PricingEvent[] events = new PricingEvent[] {
                    new PricingEvent("PRISYM", "AAPL", new BigDecimal("212.45"), "USD", "MARKET_CLOSE", "LONG", "2026-07-17T14:05:00"),
                    new PricingEvent("GPWS", "MSFT", new BigDecimal("498.10"), "USD", "INTRADAY", "LONG", "2026-07-17T14:06:00"),
                    new PricingEvent("PRISYM", "GOOGL", new BigDecimal("178.90"), "USD", "MARKET_CLOSE", "LONG", "2026-07-17T14:07:00"),
                    new PricingEvent("GPWS", "AMZN", new BigDecimal("188.30"), "USD", "INTRADAY", "SHORT", "2026-07-17T14:08:00"),
                    new PricingEvent("PRISYM", "IBM", new BigDecimal("164.40"), "USD", "MARKET_CLOSE", "LONG", "2026-07-17T14:09:00")
            };

            for (PricingEvent event : events) {
                String json = PricingEventJsonUtil.toJson(event);
                String key = event.getSecurityId();

                System.out.println("Preparing to send message with key: " + key);
                System.out.println("Message payload: " + json);

                ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC, key, json);
                RecordMetadata metadata = producer.send(record).get();

                System.out.println("Message sent successfully.");
                System.out.println("Topic: " + metadata.topic());
                System.out.println("Partition: " + metadata.partition());
                System.out.println("Offset: " + metadata.offset());
                System.out.println("---");
            }
        } catch (ExecutionException e) {
            System.err.println("Failed to send a message to Kafka.");
            e.printStackTrace();
        }
    }
}
