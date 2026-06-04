package com.example.orderservice.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderResponse {
    private Long id;
    private String customerId;
    private String productCode;
    private Integer quantity;
    private BigDecimal price;
    private String status;
}
