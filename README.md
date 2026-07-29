# Kafka Learning Lab

This repository is a beginner-friendly Kafka learning lab for GitHub Codespaces. The goal is to help you understand Kafka basics first, before moving on to a larger Java Spring Boot proof of concept.

## What is Kafka?
Kafka is a system for moving and storing event data. In simple terms, it lets different systems send messages to each other in a reliable way.

Think of it like a digital mail system for applications.

## Basic Kafka concepts
- Broker: A Kafka server that stores and serves messages.
- Topic: A named stream of messages.
- Producer: An application that writes messages into a topic.
- Consumer: An application that reads messages from a topic.
- Consumer group: A set of consumers that work together to read from a topic.
- Offset: The position of a message inside a partition.

## How this maps to your future POC
In your future business scenario:
- PRISYM and GPWS send pricing events.
- Those events go into a Kafka topic.
- A downstream consumer, such as a CDP service, reads those events.

So the flow is:
PRISYM / GPWS live feed -> Kafka topic -> CDP consumer

## Local setup with Docker Compose
This lab uses Docker Compose to run a single-node Kafka broker locally in Codespaces.

### Start Kafka
```bash
docker compose up -d
```

### Check the container
```bash
docker ps
```

## Create a topic
Create a topic named pricing-events:

```bash
docker exec kafka /opt/kafka/bin/kafka-topics.sh \
  --create \
  --topic pricing-events \
  --bootstrap-server localhost:9092 \
  --partitions 1 \
  --replication-factor 1
```

## List topics
```bash
docker exec kafka /opt/kafka/bin/kafka-topics.sh \
  --list \
  --bootstrap-server localhost:9092
```

## Describe the topic
```bash
docker exec kafka /opt/kafka/bin/kafka-topics.sh \
  --describe \
  --topic pricing-events \
  --bootstrap-server localhost:9092
```

## Start a console consumer
Open a second terminal and run:

```bash
docker exec -it kafka /opt/kafka/bin/kafka-console-consumer.sh \
  --topic pricing-events \
  --from-beginning \
  --bootstrap-server localhost:9092
```

## Start a console producer
Open a third terminal and run:

```bash
docker exec -it kafka /opt/kafka/bin/kafka-console-producer.sh \
  --topic pricing-events \
  --bootstrap-server localhost:9092
```

Then type JSON lines into the producer prompt. Example:

```json
{"sourceSystem":"PRISYM","securityId":"AAPL","price":212.45,"currency":"USD","priceType":"MARKET_CLOSE","longShortIndicator":"LONG","eventTimestamp":"2026-07-17T14:05:00"}
```

## Send sample JSON messages
You can also send the sample files from the samples folder.

### Example 1: PRISYM price event
```bash
cat samples/prisym-price-event.json | docker exec -i kafka /opt/kafka/bin/kafka-console-producer.sh \
  --topic pricing-events \
  --bootstrap-server localhost:9092
```

### Example 2: GPWS price event
```bash
cat samples/gpws-price-event.json | docker exec -i kafka /opt/kafka/bin/kafka-console-producer.sh \
  --topic pricing-events \
  --bootstrap-server localhost:9092
```

### Example 3: invalid price event
```bash
cat samples/invalid-price-event.json | docker exec -i kafka /opt/kafka/bin/kafka-console-producer.sh \
  --topic pricing-events \
  --bootstrap-server localhost:9092
```

## Files in this repository
- samples/prisym-price-event.json
- samples/gpws-price-event.json
- samples/invalid-price-event.json
- notes/kafka-basics.md

## Step 2: Java Kafka Producer and Consumer
The CLI lab showed Kafka manually through the terminal.

The Java lab in the java-kafka-lab folder shows applications producing and consuming Kafka messages with plain Java and Maven.

This is the next learning step before moving to Spring Boot Kafka later.

You can explore the Java lab here:
- java-kafka-lab/README.md
- java-kafka-lab/src/main/java/com/example/kafka/PricingEventProducer.java
- java-kafka-lab/src/main/java/com/example/kafka/PricingEventConsumer.java

## Step 3: Spring Boot Kafka Producer and Consumer
Step 1 was the Kafka CLI lab.

Step 2 was the plain Java Kafka lab.

Step 3 is a Spring Boot Kafka lab with a REST endpoint for publishing pricing events and a Kafka listener for consuming them.

This step now also includes PostgreSQL persistence so consumed events are stored in a CDP-like table.

You can explore the Spring Boot lab here:
- springboot-kafka-lab/README.md
- springboot-kafka-lab/src/main/java/com/example/springkafka/controller/PricingEventController.java
- springboot-kafka-lab/src/main/java/com/example/springkafka/service/PricingEventProducerService.java
- springboot-kafka-lab/src/main/java/com/example/springkafka/service/PricingEventConsumerService.java

## Step 4: Scheduled Live Feed Simulator
The scheduled simulator continuously generates PRISYM and GPWS-style pricing events and publishes them into Kafka, helping simulate a live feed into the CDP consumer.

This step keeps the learning flow simple:
- no external API
- no database yet
- no complex infrastructure
- just a beginner-friendly simulator driving Kafka events in real time

You can explore the simulator in the Spring Boot lab README and start it with the live simulator endpoints.

## Next steps
Once you are comfortable with the Spring Boot Kafka basics, the next step can be adding PostgreSQL to persist consumed messages.
