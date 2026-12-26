package com.wboaventura.pedidos_estoque.service;

import com.wboaventura.pedidos_estoque.dto.product.ProductRequest;
import com.wboaventura.pedidos_estoque.entity.Product;
import com.wboaventura.pedidos_estoque.exception.ResourceNotFoundException;
import com.wboaventura.pedidos_estoque.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    ProductRepository repository;
    @InjectMocks
    ProductService service;

    @Test
    void naoCadastraSkuRepetido() {
        when(repository.existsBySku("ABC-1")).thenReturn(true);
        var request = new ProductRequest("ABC-1", "Teclado", new BigDecimal("100.00"), 5);

        assertThrows(IllegalStateException.class, () -> service.create(request));
        verify(repository, never()).save(any());
    }

    @Test
    void produtoDesativadoNaoEEncontrado() {
        Product product = new Product("ABC-1", "Teclado", new BigDecimal("100.00"), 5);
        product.deactivate();
        when(repository.findById(1L)).thenReturn(Optional.of(product));

        assertThrows(ResourceNotFoundException.class, () ->  service.find(1L));
    }

}
