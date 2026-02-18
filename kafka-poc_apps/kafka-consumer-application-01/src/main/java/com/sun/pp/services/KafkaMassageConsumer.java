package com.sun.pp.services;

import com.sun.pp.common.KafkaStaticValueProvider;
import com.sun.pp.dto.Employee;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMassageConsumer {

    @KafkaListener(topics = KafkaStaticValueProvider.TOPIC_NAME, groupId = KafkaStaticValueProvider.CONSUMER_GROUP_NAME)
    public void consume1(Employee employee){
        System.out.println("This is message consumed by 1 :  "+ employee);
    }

    @KafkaListener(topics = KafkaStaticValueProvider.TOPIC_NAME, groupId = KafkaStaticValueProvider.CONSUMER_GROUP_NAME)
    public void consume2(Employee employee){
        System.out.println("This is message consumed by 2 :  "+ employee);
    }

    @KafkaListener(topics = KafkaStaticValueProvider.TOPIC_NAME, groupId = KafkaStaticValueProvider.CONSUMER_GROUP_NAME)
    public void consume3(Employee employee){
        System.out.println("This is message consumed by 3 :  "+ employee);
    }

    @KafkaListener(topics = KafkaStaticValueProvider.TOPIC_NAME, groupId = KafkaStaticValueProvider.CONSUMER_GROUP_NAME)
    public void consume4(Employee employee){
        System.out.println("This is message consumed by 4 :  "+ employee);
    }

}
