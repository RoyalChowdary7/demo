package com.example.demo;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class ProductRepositoryTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void shouldSaveAndFindProduct() {
        Product saved = repository.save(new Product("Laptop", 1200.50));

        assertNotNull(saved.getId());

        Optional<Product> found = repository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Laptop", found.get().getName());
        assertEquals(1200.50, found.get().getPrice());
    }

    @Test
    void shouldDeleteProduct() {
        Product saved = repository.save(new Product("Keyboard", 75.25));
        repository.deleteById(saved.getId());

        assertFalse(repository.existsById(saved.getId()));
    }
}

