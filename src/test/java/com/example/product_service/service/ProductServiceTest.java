package com.example.product_service.service;

import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    @Mock
    private ProductRepository repo;

    @InjectMocks
    private ProductService service;

    private Product product;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        product = new Product();
        product.setId("p1");
        product.setName("Laptop");
        product.setPrice(50000.0);
        product.setDescription("Gaming Laptop");
    }

    @Test
    void shouldReturnAllProducts() {
        when(repo.findAll()).thenReturn(List.of(product));

        List<Product> result = service.getAllProducts();

        assertEquals(1, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoProducts() {
        when(repo.findAll()).thenReturn(List.of());

        List<Product> result = service.getAllProducts();

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCreateProductSuccessfully() {
        when(repo.save(product)).thenReturn(product);

        Product saved = service.createProduct(product);

        assertNotNull(saved);
        assertEquals("Laptop", saved.getName());
        verify(repo).save(product);
    }

    @Test
    void shouldThrowExceptionWhenProductIsNull() {
        assertThrows(Exception.class, () -> {
            service.createProduct(null);
        });
    }

    @Test
    void shouldReturnProductById() {
        when(repo.findById("p1")).thenReturn(Optional.of(product));

        Product result = service.getProductById("p1");

        assertEquals("Laptop", result.getName());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(repo.findById("p1")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            service.getProductById("p1");
        });
    }

    @Test
    void shouldDeleteProduct() {
        doNothing().when(repo).deleteById("p1");

        service.deleteProduct("p1");

        verify(repo, times(1)).deleteById("p1");
    }

    @Test
    void shouldHandleDeleteNonExistingProduct() {
        doThrow(new RuntimeException("Not found"))
                .when(repo).deleteById("p2");

        assertThrows(RuntimeException.class, () -> {
            service.deleteProduct("p2");
        });
    }
}