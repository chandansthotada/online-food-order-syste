package com.example.deliveryservice.service;

import com.example.deliveryservice.dto.DeliveryRequest;
import com.example.deliveryservice.dto.DeliveryResponse;
import com.example.deliveryservice.entity.Delivery;
import com.example.deliveryservice.repository.DeliveryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Slf4j
@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final Random random = new Random();
    private final String[] drivers = {"Alice", "Bob", "Charlie", "David", "Eve"};

    public DeliveryService(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    public DeliveryResponse startDelivery(DeliveryRequest request) {
        log.info("Assigning driver for Order ID: {}", request.getOrderId());
        
        String assignedDriver = drivers[random.nextInt(drivers.length)];
        
        Delivery delivery = new Delivery();
        delivery.setOrderId(request.getOrderId());
        delivery.setDriverName(assignedDriver);
        delivery.setDelivered(true);
        delivery.setDeliveredAt(LocalDateTime.now());
        
        delivery = deliveryRepository.save(delivery);
        
        log.info("Order ID: {} delivered by driver: {}", request.getOrderId(), assignedDriver);

        return new DeliveryResponse(delivery.getId(), delivery.getOrderId(), delivery.getDriverName(), delivery.getDelivered(), "Delivery successful");
    }
}
