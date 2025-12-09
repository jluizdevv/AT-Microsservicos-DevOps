package com.example.order_service.dto;

public record OrderResponse(
        String productName,
        Double unitPrice,
        Integer quantity,
        Double totalValue
) {}
