package com.toska.rabbitmqapplication.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Value("${rabbitmq.queue.text}")
    private String rabbitMqQueue;

    @Value("${rabbitmq.queue.json}")
    private String rabbitMqJsonQueue;

    @Value("${rabbitmq.exchange}")
    private String rabbitMqExchange;

    @Value("${rabbitmq.routing.key.text}")
    private String rabbitMqRoutingKey;

    @Value("${rabbitmq.routing.key.json}")
    private String rabbitMqJsonRoutingKey;

    // spring bean for rabbitmq queue
    @Bean
    public Queue queue() {
        return new Queue(rabbitMqQueue);
    }

    // spring bean for json rabbitmq queue
    @Bean
    public Queue jsonQueue() {
        return new Queue(rabbitMqJsonQueue);
    }

    // spring bean for rabbitmq exchange
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(rabbitMqExchange);
    }

    // spring bean for rabbitmq binding
    @Bean
    public Binding binding(@Qualifier("queue") Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(rabbitMqRoutingKey);
    }

    // spring bean for json rabbitmq binding
    @Bean
    public Binding jsonBinding(@Qualifier("jsonQueue") Queue jsonQueue, TopicExchange exchange) {
        return BindingBuilder.bind(jsonQueue).to(exchange).with(rabbitMqJsonRoutingKey);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }

}
