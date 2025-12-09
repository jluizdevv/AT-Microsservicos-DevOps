package com.example.order_service;

import com.example.order_service.client.ProductClient;
import com.example.order_service.dto.OrderResponse;
import com.example.order_service.dto.ProductDTO;
import com.example.order_service.service.OrderService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private ProductClient productClient;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldCalculateTotalCorrectly() {
        ProductDTO mockProduct = new ProductDTO(1L, "Mouse", 50.0);
        Mockito.when(productClient.getProductById(1L)).thenReturn(mockProduct);

        OrderResponse response = orderService.processOrder(1L, 3);

        Assertions.assertEquals(150.0, response.totalValue());
        Assertions.assertEquals("Mouse", response.productName());
        Mockito.verify(productClient, Mockito.times(1)).getProductById(1L);
    }

    @Test
    void shouldThrowExceptionWhenClientFails() {
        Mockito.when(productClient.getProductById(99L)).thenThrow(new RuntimeException("API Down"));

        Assertions.assertThrows(RuntimeException.class, () -> orderService.processOrder(99L, 1));
    }
}