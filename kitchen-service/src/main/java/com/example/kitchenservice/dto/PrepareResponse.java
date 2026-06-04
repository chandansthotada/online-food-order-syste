package com.example.kitchenservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrepareResponse {
    private Long ticketId;
    private Long orderId;
    private boolean ready;
    private String message;
}
