package com.example.kitchenservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PrepareRequest {
    @NotNull(message = "Order ID is mandatory")
    private Long orderId;
    
    private String productCode;
    private Integer quantity;
}
