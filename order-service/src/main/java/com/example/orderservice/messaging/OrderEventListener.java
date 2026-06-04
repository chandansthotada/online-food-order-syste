package com.example.orderservice.messaging;

import com.example.orderservice.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.RuntimeService;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class OrderEventListener {

    private final RuntimeService runtimeService;

    public OrderEventListener(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @JmsListener(destination = "order.created", containerFactory = "myFactory")
    public void receiveOrderCreatedEvent(OrderCreatedEvent event) {
        log.info("Received order.created event from ActiveMQ. Order ID: {}, Customer: {}, Product: {}, Quantity: {}, Price: {}",
                event.getOrderId(), event.getCustomerId(), event.getProductCode(), event.getQuantity(), event.getPrice());

        Map<String, Object> variables = new HashMap<>();
        variables.put("orderId", event.getOrderId());
        variables.put("amount", event.getPrice());
        
        log.info("Starting Camunda process 'order-process' for Order ID: {}", event.getOrderId());
        runtimeService.startProcessInstanceByKey("order-process", variables);
        log.info("Camunda process 'order-process' started successfully for Order ID: {}", event.getOrderId());
    }
}
