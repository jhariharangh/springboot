package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQConsumer {

    @RabbitListener(queues = "${rabbitmq.queue}")
    public void recievedMessage(User user) {
        System.out.println("Recieved Message From RabbitMQ: " + user);
    }
}
