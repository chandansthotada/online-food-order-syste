package com.example.kitchenservice.controller;

import com.example.kitchenservice.dto.PrepareRequest;
import com.example.kitchenservice.dto.PrepareResponse;
import com.example.kitchenservice.service.KitchenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kitchen")
public class KitchenController {

    private final KitchenService kitchenService;

    public KitchenController(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @PostMapping("/prepare")
    public ResponseEntity<PrepareResponse> prepareOrder(@Valid @RequestBody PrepareRequest request) {
        PrepareResponse response = kitchenService.prepareOrder(request);
        return ResponseEntity.ok(response);
    }
}
