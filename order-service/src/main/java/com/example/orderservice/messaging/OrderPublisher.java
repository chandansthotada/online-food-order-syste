package com.example.orderservice.messaging;

import com.example.orderservice.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderPublisher {

    private final JmsTemplate jmsTemplate;

    public OrderPublisher(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void publishOrderCreatedEvent(OrderCreatedEvent event) {
        try {
            log.info("Attempting to publish order.created event for Order ID: {}", event.getOrderId());
            jmsTemplate.convertAndSend("order.created", event);
            log.info("Successfully published order.created event for Order ID: {}", event.getOrderId());
        } catch (Exception e) {
            log.error("Failed to publish order.created event for Order ID: {}", event.getOrderId(), e);
        }
    }
}
