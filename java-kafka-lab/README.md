# Java Kafka Lab

This lab adds a simple Java-based Kafka producer and consumer to the repository.

## What this lab does
This step shows the next level of Kafka learning:
- a Java producer publishes pricing events to Kafka
- a Java consumer reads those events back from Kafka

In this business story:
- PRISYM and GPWS act like simulated live feed systems
- they publish pricing events into Kafka
- CDP is the simulated consumer that reads them

## Why the message key is the securityId
The Kafka message key is set to the security ID such as AAPL or MSFT.

Using the security ID as the key is useful because messages for the same security will go to the same partition. This helps keep related events together.

## Key Kafka ideas in this lab
- Topic: the named stream where pricing events are stored
- Partition: the internal split of a topic
- Offset: the position of a message inside a partition
- Consumer group: a group of consumers that share the work of reading messages

## Start Kafka from the repo root
From the root of this repository, run:

```bash
docker compose up -d
```

## Create the topic if needed
If the topic does not already exist, create it with:

```bash
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --create --topic pricing-events --bootstrap-server localhost:9092
```

## List topics
```bash
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --list --bootstrap-server localhost:9092
```

## Go to the Java lab
```bash
cd java-kafka-lab
```

## Compile the project
```bash
mvn clean compile
```

## Run the consumer
Open one terminal and run:

```bash
mvn exec:java -Dexec.mainClass="com.example.kafka.PricingEventConsumer"
```

## Run the producer
Open another terminal and run:

```bash
mvn exec:java -Dexec.mainClass="com.example.kafka.PricingEventProducer"
```

## Test the full flow
1. Start Kafka.
2. Create the topic.
3. Run the consumer.
4. Run the producer.
5. Watch the consumer print each event as it arrives.

That shows the full flow:
PRISYM / GPWS -> Kafka topic -> CDP consumer
