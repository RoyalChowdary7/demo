package com.example.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductTest {

    @Test
    void shouldStoreAndReturnProductData() {
        Product product = new Product("Laptop", 1200.50);
        product.setId(1L);

        assertEquals(1L, product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(1200.50, product.getPrice());
    }

    @Test
    void shouldUpdateProductData() {
        Product product = new Product("Laptop", 1200.50);

        product.setName("Keyboard");
        product.setPrice(75.25);

        assertEquals("Keyboard", product.getName());
        assertEquals(75.25, product.getPrice());
    }
}

