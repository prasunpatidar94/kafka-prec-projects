package com.sun.pp.controller;

import com.sun.pp.dto.Employee;
import com.sun.pp.services.KafkaMassagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("producer_app")
public class ProducerRestController {

    @Autowired
    private KafkaMassagePublisher kafkaMassagePublisher;

    // localhost:9191/producer_app/publish?message=kk
    @PostMapping("/publish")
    public ResponseEntity<String> producerMessage(@RequestParam String message) {

        try {
            kafkaMassagePublisher.publishMessage(message);
            return ResponseEntity.ok("Message sent to Kafka successfully");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Failed...!");
        }
    }
    @PostMapping("/list/sms")
    public ResponseEntity<String> listProducerMessage() {

        try {
            kafkaMassagePublisher.listOfPublishMessage();
            return ResponseEntity.ok("Message sent to Kafka successfully");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Failed...!");
        }
    }

    @PostMapping("/event")
    public ResponseEntity<String> producerEvent(@RequestBody Employee employee) {

        try {
            kafkaMassagePublisher.publishEvents(employee);
            return ResponseEntity.ok("Message sent to Kafka successfully");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Failed...!");
        }
    }
}
