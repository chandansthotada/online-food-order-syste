package com.example.orderservice.delegate;

import com.example.orderservice.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component("deliveryDelegate")
public class DeliveryDelegate implements JavaDelegate {

    private final RestTemplate restTemplate;
    private final OrderService orderService;

    public DeliveryDelegate(RestTemplate restTemplate, OrderService orderService) {
        this.restTemplate = restTemplate;
        this.orderService = orderService;
    }

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Long orderId = (Long) execution.getVariable("orderId");

        log.info("Workflow Progress: Dispatching delivery for Order ID: {}", orderId);
        orderService.updateOrderStatus(orderId, "OUT_FOR_DELIVERY");

        String deliveryServiceUrl = "http://localhost:8083/delivery/start";

        Map<String, Object> request = new HashMap<>();
        request.put("orderId", orderId);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(deliveryServiceUrl, request, Map.class);
            Map<String, Object> responseBody = response.getBody();

            boolean delivered = false;
            String driverName = "Unknown";
            
            if (responseBody != null) {
                if (Boolean.TRUE.equals(responseBody.get("delivered"))) {
                    delivered = true;
                }
                if (responseBody.get("driverName") != null) {
                    driverName = (String) responseBody.get("driverName");
                }
            }

            log.info("Workflow Progress: Delivery status for Order ID: {}: {} (Driver: {})", orderId, delivered ? "DELIVERED" : "FAILED", driverName);
            
            if (delivered) {
                orderService.updateOrderStatus(orderId, "DELIVERED");
            }

            execution.setVariable("deliverySuccessful", delivered);
            execution.setVariable("assignedDriver", driverName);

        } catch (Exception e) {
            log.error("Error communicating with Delivery Service", e);
            execution.setVariable("deliverySuccessful", false);
        }
    }
}
