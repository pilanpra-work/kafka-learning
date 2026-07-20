package com.example.kafka;

import java.math.BigDecimal;

public class PricingEvent {
    private String sourceSystem;
    private String securityId;
    private BigDecimal price;
    private String currency;
    private String priceType;
    private String longShortIndicator;
    private String eventTimestamp;

    public PricingEvent() {
        // Default constructor required for Jackson deserialization
    }

    public PricingEvent(String sourceSystem, String securityId, BigDecimal price, String currency,
                        String priceType, String longShortIndicator, String eventTimestamp) {
        this.sourceSystem = sourceSystem;
        this.securityId = securityId;
        this.price = price;
        this.currency = currency;
        this.priceType = priceType;
        this.longShortIndicator = longShortIndicator;
        this.eventTimestamp = eventTimestamp;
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

    @Override
    public String toString() {
        return "PricingEvent{" +
                "sourceSystem='" + sourceSystem + '\'' +
                ", securityId='" + securityId + '\'' +
                ", price=" + price +
                ", currency='" + currency + '\'' +
                ", priceType='" + priceType + '\'' +
                ", longShortIndicator='" + longShortIndicator + '\'' +
                ", eventTimestamp='" + eventTimestamp + '\'' +
                '}';
    }
}
