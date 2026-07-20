# Kafka basics

## Topic
A topic is a named stream of messages. Think of it like a mailbox or a channel where related events are stored.

## Producer
A producer sends messages into a topic.

## Consumer
A consumer reads messages from a topic.

## Broker
A broker is a Kafka server that stores and manages messages.

## Partition
A partition is a shard of a topic. It allows Kafka to scale and process messages in parallel.

## Offset
An offset is the position of a message inside a partition. It is how Kafka keeps track of what a consumer has read.

## Consumer group
A consumer group is a set of consumers that work together to read from a topic. Each consumer in the group can read a different partition.

## Message key
A message key helps decide which partition a message goes to. It is useful when messages with the same key should stay together.

## Replay
Kafka can replay old messages because data is retained for a period of time.

## Retention
Retention is how long Kafka keeps messages before they are deleted or compacted.

## Dead-letter topic
A dead-letter topic is a place for messages that could not be processed successfully.


<!-- cd /workspaces/kafka-learning
docker compose up -d
docker ps
docker exec kafka /opt/kafka/bin/kafka-topics.sh --create --topic pricing-events --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
docker exec -it kafka /opt/kafka/bin/kafka-console-consumer.sh --topic pricing-events --from-beginning --bootstrap-server localhost:9092 -->

<!-- 
docker exec -it kafka /opt/kafka/bin/kafka-console-producer.sh --topic pricing-events --bootstrap-server localhost:9092 -->