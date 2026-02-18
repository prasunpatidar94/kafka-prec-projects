package com.sun.pp.common;

public record KafkaStaticValueProvider(String name) {
    public static final String TOPIC_NAME="sun-config-topic-02";
    public static final String CONSUMER_GROUP_NAME="sun-config-consumer-02";
}
