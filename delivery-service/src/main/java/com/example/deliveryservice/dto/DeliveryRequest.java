package com.example.deliveryservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeliveryRequest {
    @NotNull(message = "Order ID is mandatory")
    private Long orderId;
}
