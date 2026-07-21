package com.example.springkafka.service;

import com.example.springkafka.model.CdpPricingEventEntity;
import com.example.springkafka.model.PricingEvent;
import com.example.springkafka.repository.CdpPricingEventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class CdpPersistenceService {
    private final CdpPricingEventRepository repository;

    public CdpPersistenceService(CdpPricingEventRepository repository) {
        this.repository = repository;
    }

    public void saveConsumedEvent(PricingEvent event) {
        CdpPricingEventEntity entity = new CdpPricingEventEntity(
                event.getSourceSystem(),
                event.getSecurityId(),
                event.getPrice(),
                event.getCurrency(),
                event.getPriceType(),
                event.getLongShortIndicator(),
                event.getEventTimestamp(),
                Instant.now().toString()
        );
        repository.save(entity);
    }
}
