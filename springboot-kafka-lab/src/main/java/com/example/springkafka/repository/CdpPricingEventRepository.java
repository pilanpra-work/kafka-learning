package com.example.springkafka.repository;

import com.example.springkafka.model.CdpPricingEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CdpPricingEventRepository extends JpaRepository<CdpPricingEventEntity, Long> {
}
