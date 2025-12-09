package com.example.order_service.controller;

import com.example.order_service.dto.OrderResponse;
import com.example.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestParam Long productId, @RequestParam Integer quantity) {
        return ResponseEntity.ok(service.processOrder(productId, quantity));
    }
}
