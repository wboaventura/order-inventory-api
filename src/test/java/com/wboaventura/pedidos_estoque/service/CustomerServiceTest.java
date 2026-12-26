package com.wboaventura.pedidos_estoque.service;


import com.wboaventura.pedidos_estoque.dto.customer.CustomerRequest;
import com.wboaventura.pedidos_estoque.exception.ResourceNotFoundException;
import com.wboaventura.pedidos_estoque.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock CustomerRepository repository;
    @InjectMocks CustomerService service;

    @Test
    void naoCadastraEmailRepetido() {
        when(repository.existsByEmail("ana@teste.com")).thenReturn(true);
        var request = new CustomerRequest("Ana", "ana@teste.com", "12345678909");

        assertThrows(IllegalStateException.class, () -> service.create(request));
        verify(repository, never()).save(any());
    }

    @Test
    void clienteInexistente() {
        assertThrows(ResourceNotFoundException.class, () -> service.find(99L));
    }

}
