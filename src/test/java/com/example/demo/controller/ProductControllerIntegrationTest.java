package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerIntegrationTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private Product product1;
    private Product product2;

    @BeforeEach
    void setUp() {
        product1 = new Product(1L, "Laptop", 1200.0);
        product2 = new Product(2L, "Smartphone", 800.0);
    }

    @Test
    void testGetAllProducts_Success() {
        // Arrange
        List<Product> products = Arrays.asList(product1, product2);
        when(productService.getAllProducts()).thenReturn(products);

        // Act
        List<Product> result = productController.getAllProducts();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals(1200.0, result.get(0).getPrice());
        assertEquals(2L, result.get(1).getId());
        assertEquals("Smartphone", result.get(1).getName());
        assertEquals(800.0, result.get(1).getPrice());
        verify(productService, times(1)).getAllProducts();
    }

    @Test
    void testGetAllProducts_EmptyList() {
        // Arrange
        when(productService.getAllProducts()).thenReturn(Arrays.asList());

        // Act
        List<Product> result = productController.getAllProducts();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productService, times(1)).getAllProducts();
    }

    @Test
    void testGetProductById_Success() {
        // Arrange
        when(productService.getProductById(1L)).thenReturn(product1);

        // Act
        ResponseEntity<Product> response = productController.getProductById(1L);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Laptop", response.getBody().getName());
        assertEquals(1200.0, response.getBody().getPrice());
        verify(productService, times(1)).getProductById(1L);
    }

    @Test
    void testGetProductById_NotFound() {
        // Arrange
        when(productService.getProductById(999L)).thenReturn(null);

        // Act
        ResponseEntity<Product> response = productController.getProductById(999L);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(productService, times(1)).getProductById(999L);
    }
}
