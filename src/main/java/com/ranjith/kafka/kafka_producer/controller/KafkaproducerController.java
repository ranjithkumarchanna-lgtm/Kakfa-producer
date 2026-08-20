package com.ranjith.kafka.kafka_producer.controller;

import com.ranjith.kafka.kafka_producer.service.KafkaProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka/produce")
@Slf4j
public class KafkaproducerController {
    private final KafkaProducer kafkaProducer;

    public KafkaproducerController(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody String message) {
        kafkaProducer.sendMessage(message);
        return "Message sent to Kafka topic: " + message;
    }
}
