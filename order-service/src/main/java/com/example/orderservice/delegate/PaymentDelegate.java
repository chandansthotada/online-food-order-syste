package com.example.orderservice.delegate;

import com.example.orderservice.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component("paymentDelegate")
public class PaymentDelegate implements JavaDelegate {

    private final RestTemplate restTemplate;
    private final OrderService orderService;

    public PaymentDelegate(RestTemplate restTemplate, OrderService orderService) {
        this.restTemplate = restTemplate;
        this.orderService = orderService;
    }

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Long orderId = (Long) execution.getVariable("orderId");
        BigDecimal amount = (BigDecimal) execution.getVariable("amount");

        log.info("Workflow Progress: Starting Payment processing for Order ID: {}", orderId);
        orderService.updateOrderStatus(orderId, "PAYMENT_PROCESSING");

        String paymentServiceUrl = "http://localhost:8081/payments/process";
        
        Map<String, Object> request = new HashMap<>();
        request.put("orderId", orderId);
        request.put("amount", amount);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(paymentServiceUrl, request, Map.class);
            Map<String, Object> responseBody = response.getBody();
            
            boolean paymentSuccessful = false;
            if (responseBody != null && "SUCCESS".equals(responseBody.get("status"))) {
                paymentSuccessful = true;
            }
            
            log.info("Workflow Progress: Payment result for Order ID: {}: {}", orderId, paymentSuccessful ? "SUCCESS" : "FAILED");
            execution.setVariable("paymentSuccessful", paymentSuccessful);

            if (!paymentSuccessful) {
                log.info("Workflow Progress: Payment failed, cancelling Order ID: {}", orderId);
                orderService.updateOrderStatus(orderId, "CANCELLED");
            }
            
        } catch (Exception e) {
            log.error("Error communicating with Payment Service", e);
            execution.setVariable("paymentSuccessful", false);
            orderService.updateOrderStatus(orderId, "CANCELLED");
        }
    }
}
