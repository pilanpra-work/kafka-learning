package com.example.springkafka.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cdp_pricing_event")
public class CdpPricingEventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "source_system", nullable = false)
    private String sourceSystem;

    @Column(name = "security_id", nullable = false)
    private String securityId;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "currency", nullable = false)
    private String currency;

    @Column(name = "price_type")
    private String priceType;

    @Column(name = "long_short_indicator")
    private String longShortIndicator;

    @Column(name = "event_timestamp", nullable = false)
    private String eventTimestamp;

    @Column(name = "created_at", nullable = false)
    private String createdAt;

    public CdpPricingEventEntity() {
    }

    public CdpPricingEventEntity(String sourceSystem, String securityId, BigDecimal price, String currency,
                                 String priceType, String longShortIndicator, String eventTimestamp, String createdAt) {
        this.sourceSystem = sourceSystem;
        this.securityId = securityId;
        this.price = price;
        this.currency = currency;
        this.priceType = priceType;
        this.longShortIndicator = longShortIndicator;
        this.eventTimestamp = eventTimestamp;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSourceSystem() {
        return sourceSystem;
    }

    public void setSourceSystem(String sourceSystem) {
        this.sourceSystem = sourceSystem;
    }

    public String getSecurityId() {
        return securityId;
    }

    public void setSecurityId(String securityId) {
        this.securityId = securityId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getPriceType() {
        return priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public String getLongShortIndicator() {
        return longShortIndicator;
    }

    public void setLongShortIndicator(String longShortIndicator) {
        this.longShortIndicator = longShortIndicator;
    }

    public String getEventTimestamp() {
        return eventTimestamp;
    }

    public void setEventTimestamp(String eventTimestamp) {
        this.eventTimestamp = eventTimestamp;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
