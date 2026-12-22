package com.example.fg_backend.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaNotificationConsumer {

    @KafkaListener(
        topics="machine-notifications",
        groupId = "factoryguard-notifications"
    )

    public void receiveNotifications(String message)
    {
        System.out.println("Notification received: "+message);
    }
    
}
