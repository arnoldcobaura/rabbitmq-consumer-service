package com.empresa.demorabbitmq.rabbitmq_consumer_service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    @RabbitListener(queues = "orders-queue")
    public void receive(String message) {
        System.out.println("Mensaje recibido de RabbitMQ: " + message);
    }
}