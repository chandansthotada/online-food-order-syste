package com.example.paymentservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentRequest {
    @NotNull(message = "Order ID is mandatory")
    private Long orderId;

    @NotNull(message = "Amount is mandatory")
    private BigDecimal amount;
}
