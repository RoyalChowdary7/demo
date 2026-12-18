package com.example.demo;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {

    @Mock
    private EmployeeRepository repository;

    private EmployeeController controller;

    @BeforeEach
    void setUp() {
        controller = new EmployeeController(repository);
    }

    @Test
    void shouldCreateEmployee() {
        Employee employee = new Employee(null, "Alex", "Engineering", 75000, "alex@example.com");
        employee.setId(1L);
        when(repository.save(any(Employee.class))).thenReturn(employee);

        ResponseEntity<Employee> result = controller.create(
                new Employee(null, "Alex", "Engineering", 75000, "alex@example.com"));

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertNotNull(result.getHeaders().getLocation());
        assertEquals("/api/employees/1", result.getHeaders().getLocation().getPath());
        assertEquals("alex@example.com", result.getBody().getEmail());
        verify(repository).save(any(Employee.class));
    }

    @Test
    void shouldGetEmployeeById() {
        Employee employee = new Employee(null, "Alex", "Engineering", 75000, "alex@example.com");
        employee.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        ResponseEntity<Employee> result = controller.getById(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("Alex", result.getBody().getName());
        assertEquals("alex@example.com", result.getBody().getEmail());
    }

    @Test
    void shouldUpdateEmployeeEmail() {
        Employee existing = new Employee(null, "Alex", "Engineering", 75000, "old@example.com");
        existing.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        ResponseEntity<Employee> result = controller.update(
                1L, new Employee(null, "Alex", "Engineering", 75000, "new@example.com"));

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
        assertEquals("new@example.com", result.getBody().getEmail());
    }

    @Test
    void shouldDeleteEmployee() {
        when(repository.existsById(1L)).thenReturn(true);

        ResponseEntity<Void> result = controller.delete(1L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(repository).deleteById(1L);
    }
}
