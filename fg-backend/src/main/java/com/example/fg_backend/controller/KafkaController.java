package com.example.fg_backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.fg_backend.service.KafkaService;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/api/kafka")
public class KafkaController {
    public final KafkaService ks;

    public KafkaController(KafkaService ks) {
        this.ks = ks;
    }
    
    @PostMapping("/send")
    public String sendNotification(@RequestBody String message)
    {
        ks.sendNotification(message);
        return "Message has been sent to kafka";
    }
}
