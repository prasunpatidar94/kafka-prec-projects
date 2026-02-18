package com.sun.pp.services;

import com.sun.pp.common.KafkaStaticValueProvider;
import com.sun.pp.dto.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaMassagePublisher {

    @Autowired
    private  KafkaTemplate<String, Object> kafkaTemplate;


    public void publishMessage(String message) {

        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(KafkaStaticValueProvider.TOPIC_NAME, message);
        future.whenComplete(
                (info, ex)
                        -> System.out.println(
                        (ex == null && info != null) ? "message published successfully and offSet is" + info.getRecordMetadata().offset() : "message published successfully"
                )
        );

    }
    public void publishEvents(Employee employee) {

        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send(KafkaStaticValueProvider.TOPIC_NAME, employee);
        future.whenComplete(
                (info, ex)
                        -> System.out.println(
                        (ex == null && info != null) ? "Event published successfully and offSet is" + info.getRecordMetadata().offset() : "Event published successfully"
                )
        );

    }
    public void listOfPublishMessage(){
        for (int i=0 ;i<=2000000 ;i++){
            publishMessage("Jay Shree Mahakal..! : "+i);
        }

    }
}
