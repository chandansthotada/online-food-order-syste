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
@Component("kitchenDelegate")
public class KitchenDelegate implements JavaDelegate {

    private final RestTemplate restTemplate;
    private final OrderService orderService;

    public KitchenDelegate(RestTemplate restTemplate, OrderService orderService) {
        this.restTemplate = restTemplate;
        this.orderService = orderService;
    }

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        Long orderId = (Long) execution.getVariable("orderId");

        log.info("Workflow Progress: Starting Kitchen preparation for Order ID: {}", orderId);
        orderService.updateOrderStatus(orderId, "KITCHEN_PREPARING");

        String kitchenServiceUrl = "http://localhost:8082/kitchen/prepare";

        Map<String, Object> request = new HashMap<>();
        request.put("orderId", orderId);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(kitchenServiceUrl, request, Map.class);
            Map<String, Object> responseBody = response.getBody();

            boolean ready = false;
            if (responseBody != null && Boolean.TRUE.equals(responseBody.get("ready"))) {
                ready = true;
            }

            log.info("Workflow Progress: Kitchen preparation status for Order ID: {}: {}", orderId, ready ? "READY" : "NOT READY");
            execution.setVariable("kitchenReady", ready);

        } catch (Exception e) {
            log.error("Error communicating with Kitchen Service", e);
            execution.setVariable("kitchenReady", false);
        }
    }
}
