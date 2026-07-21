CREATE TABLE IF NOT EXISTS cdp_pricing_event (
    id BIGSERIAL PRIMARY KEY,
    source_system VARCHAR(100) NOT NULL,
    security_id VARCHAR(100) NOT NULL,
    price NUMERIC(10, 2) NOT NULL,
    currency VARCHAR(50) NOT NULL,
    price_type VARCHAR(100),
    long_short_indicator VARCHAR(50),
    event_timestamp VARCHAR(100) NOT NULL,
    created_at VARCHAR(100) NOT NULL
);
