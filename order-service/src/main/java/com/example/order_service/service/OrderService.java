package com.example.order_service.service;

import com.example.order_service.client.ProductClient;
import com.example.order_service.dto.OrderResponse;
import com.example.order_service.dto.ProductDTO;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ProductClient productClient;

    public OrderService(ProductClient productClient) {
        this.productClient = productClient;
    }

    public OrderResponse processOrder(Long productId, Integer quantity) {
        ProductDTO product = productClient.getProductById(productId);

        Double total = product.price() * quantity;

        return new OrderResponse(
                product.name(),
                product.price(),
                quantity,
                total
        );
    }
}
