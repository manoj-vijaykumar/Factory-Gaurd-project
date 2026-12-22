package com.example.fg_backend.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {
    
    public final KafkaTemplate<String,String> kafkaTemplate;

    public KafkaService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendNotification(String message)
    {
        kafkaTemplate.send("machine-notifications",message);
        System.out.println("Notification sent to kafka: "+message);
    }

}
