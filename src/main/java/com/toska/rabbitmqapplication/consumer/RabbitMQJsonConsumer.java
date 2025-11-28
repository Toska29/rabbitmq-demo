package com.toska.rabbitmqapplication.consumer;

import com.toska.rabbitmqapplication.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonConsumer {

    private final Logger LOGGER = LoggerFactory.getLogger(RabbitMQJsonConsumer.class);

    @RabbitListener(queues = "${rabbitmq.queue.json}")
    public void consumeJsonMessage(User user) {
        LOGGER.info(String.format("Message received -> %s", user.toString()));
    }
}
