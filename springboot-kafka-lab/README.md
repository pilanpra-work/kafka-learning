# Spring Boot Kafka Lab

This lab is the next step after the CLI and plain Java Kafka labs.

## What this lab does
This Spring Boot application shows how to:
- receive pricing events through a REST API
- publish those events to Kafka
- consume the same events with a Spring Kafka listener

In this learning story:
- PRISYM and GPWS are simulated live feed systems
- Kafka is the event channel
- CDP is the simulated consumer system

## How this maps to your learning context
The flow is:
PRISYM / GPWS -> Kafka topic -> CDP consumer

The app publishes pricing events to the pricing-events topic and a Spring Kafka consumer reads them back.

## What the main pieces do
- KafkaTemplate: sends messages to Kafka
- @KafkaListener: listens for messages from Kafka
- Topic: the named stream of events
- Consumer group: the group that reads the topic together

## Why securityId is used as the Kafka key
The securityId is used as the message key so messages for the same security are routed to the same partition.

## How this is different from the plain Java lab
The plain Java lab used the Kafka client directly.

This Spring Boot lab uses:
- Spring Web for REST endpoints
- Spring for Apache Kafka for producer and consumer support
- Spring Boot configuration instead of manual Java configuration

## Start Kafka and PostgreSQL from the repository root
```bash
docker compose up -d
```

This starts:
- Kafka on localhost:9092
- PostgreSQL on localhost:5432

## List Kafka topics
```bash
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --list --bootstrap-server localhost:9092
```

## Create the topic if needed
```bash
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --create --topic pricing-events --bootstrap-server localhost:9092
```

## Go to the Spring Boot lab
```bash
cd springboot-kafka-lab
```

## Run the application
```bash
mvn spring-boot:run
```

## Health check
```bash
curl http://localhost:8080/api/pricing-events/health
```

## Publish a PRISYM sample event
```bash
curl -X POST http://localhost:8080/api/pricing-events/sample/prisym
```

## Publish a GPWS sample event
```bash
curl -X POST http://localhost:8080/api/pricing-events/sample/gpws
```

## Publish a custom event
```bash
curl -X POST http://localhost:8080/api/pricing-events/publish \
  -H "Content-Type: application/json" \
  -d '{
    "sourceSystem": "PRISYM",
    "securityId": "AAPL",
    "price": 212.45,
    "currency": "USD",
    "priceType": "MARKET_CLOSE",
    "longShortIndicator": "LONG",
    "eventTimestamp": "2026-07-17T14:05:00"
  }'
```

## What to expect
After each POST request, look at the Spring Boot application logs.
You should see the producer publish the event and the @KafkaListener consume it.

The consumer will also save the event into the PostgreSQL table named cdp_pricing_event.

## database check
You can inspect the stored rows with:

```bash
docker exec -it postgres psql -U postgres -d kafka_learning -c "SELECT * FROM cdp_pricing_event;"
```

## Scheduled Live Feed Simulator
This simulator represents PRISYM and GPWS sending live pricing events into Kafka. It is useful for learning how continuous data flows into the Kafka topic and how the existing Kafka consumer represents CDP receiving those events.

This simulator is intentionally simple:
- It does not use any external API
- It does not use a database yet
- It only publishes generated pricing events into the existing Kafka topic

### Start Kafka and PostgreSQL from the repository root
```bash
docker compose up -d
```

### Go to the Spring Boot app
```bash
cd springboot-kafka-lab
```

### Run the app
```bash
mvn spring-boot:run
```

### Start the live simulator
In another terminal:
```bash
curl -X POST http://localhost:8080/api/live-simulator/start
```

### Check simulator status
```bash
curl http://localhost:8080/api/live-simulator/status
```

### Publish one event manually
```bash
curl -X POST http://localhost:8080/api/live-simulator/publish-once
```

### Stop the simulator
```bash
curl -X POST http://localhost:8080/api/live-simulator/stop
```

### What to watch in the logs
Watch the Spring Boot terminal to see:
- the simulator generating events
- the producer publishing events to Kafka
- the consumer receiving events from Kafka

## Next step
The next step can be to add a simple REST endpoint to read the stored CDP records back from PostgreSQL.




## add status=final;in progress;pending;delivered, add condition to only publish final status to topics, change  