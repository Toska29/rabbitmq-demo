package com.toska.rabbitmqapplication.controller;

import com.toska.rabbitmqapplication.publisher.RabbitMqProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

    private final RabbitMqProducer rabbitMqProducer;

    public MessageController(RabbitMqProducer rabbitMqProducer) {
        this.rabbitMqProducer = rabbitMqProducer;
    }

    @GetMapping("/publish")
    public ResponseEntity<?> sendMessage(@RequestParam() String message) {
        rabbitMqProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent successfully to RabbitMQ");
    }
}
