package com.example.kitchenservice.service;

import com.example.kitchenservice.dto.PrepareRequest;
import com.example.kitchenservice.dto.PrepareResponse;
import com.example.kitchenservice.entity.KitchenTicket;
import com.example.kitchenservice.repository.KitchenTicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class KitchenService {

    private final KitchenTicketRepository kitchenTicketRepository;

    public KitchenService(KitchenTicketRepository kitchenTicketRepository) {
        this.kitchenTicketRepository = kitchenTicketRepository;
    }

    public PrepareResponse prepareOrder(PrepareRequest request) {
        log.info("Received kitchen preparation request for Order ID: {}", request.getOrderId());
        
        KitchenTicket ticket = new KitchenTicket();
        ticket.setOrderId(request.getOrderId());
        ticket.setProductCode(request.getProductCode());
        ticket.setQuantity(request.getQuantity());
        ticket.setReady(false);
        ticket = kitchenTicketRepository.save(ticket);
        
        // Simulate food preparation time
        try {
            log.info("Preparing food for Order ID: {}...", request.getOrderId());
            Thread.sleep(2000); // 2 seconds simulation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        ticket.setReady(true);
        ticket.setPreparedAt(LocalDateTime.now());
        ticket = kitchenTicketRepository.save(ticket);

        log.info("Order ID: {} is ready!", request.getOrderId());

        return new PrepareResponse(ticket.getId(), ticket.getOrderId(), ticket.getReady(), "Food prepared successfully");
    }
}
