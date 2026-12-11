package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductRepository repository;

    private ProductController controller;

    @BeforeEach
    void setUp() {
        controller = new ProductController(repository);
    }

    @Test
    void shouldGetAllProducts() {
        Product laptop = new Product("Laptop", 1200.50);
        laptop.setId(1L);
        when(repository.findAll()).thenReturn(List.of(laptop));

        List<Product> result = controller.getAll();

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
    }

    @Test
    void shouldGetProductById() {
        Product laptop = new Product("Laptop", 1200.50);
        laptop.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(laptop));

        ResponseEntity<Product> result = controller.getById(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(laptop, result.getBody());
    }

    @Test
    void shouldReturnNotFoundWhenProductDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        ResponseEntity<Product> result = controller.getById(99L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void shouldCreateProduct() {
        Product laptop = new Product("Laptop", 1200.50);
        laptop.setId(1L);
        when(repository.save(any(Product.class))).thenReturn(laptop);

        ResponseEntity<Product> result = controller.create(new Product("Laptop", 1200.50));

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals("/api/products/1", result.getHeaders().getLocation().getPath());
        verify(repository).save(any(Product.class));
    }

    @Test
    void shouldUpdateProduct() {
        Product existing = new Product("Laptop", 1200.50);
        existing.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        ResponseEntity<Product> result = controller.update(1L, new Product("Keyboard", 75.25));

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Keyboard", result.getBody().getName());
        assertEquals(75.25, result.getBody().getPrice());
    }

    @Test
    void shouldDeleteProduct() {
        when(repository.existsById(1L)).thenReturn(true);

        ResponseEntity<Void> result = controller.delete(1L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(repository).deleteById(1L);
    }

    @Test
    void shouldReturnNotFoundWhenDeletingMissingProduct() {
        when(repository.existsById(99L)).thenReturn(false);

        ResponseEntity<Void> result = controller.delete(99L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertTrue(result.getBody() == null);
    }
}

