package com.example.product_service;

import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;
import com.example.product_service.service.ProductService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldReturnProductWhenFound() {
        Product mockProduct = new Product(1L, "Test", 100.0);
        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(mockProduct));

        Product result = service.findById(1L);

        Assertions.assertNotNull(result);
        Assertions.assertEquals("Test", result.getName());
    }

    @Test
    void shouldThrowExceptionWhenNotFound() {
        Mockito.when(repository.findById(99L)).thenReturn(Optional.empty());

        Assertions.assertThrows(RuntimeException.class, () -> service.findById(99L));
    }
}
