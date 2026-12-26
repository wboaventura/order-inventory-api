package com.wboaventura.pedidos_estoque.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {

    private Product product() {

        return new Product("ABC-1", "Teclado", new BigDecimal("100.00"), 5);
    }

    @Test
    void baixaEDevolveEstoque(){
        Product product = product();

        product.decreaseStock(5);
        assertEquals(0, product.getStockQuantity());

        product.increaseStock(2);
        assertEquals(2, product.getStockQuantity());
    }

    @Test
    void naoBaixaMaisQueOSaldo() {
        Product product = product();

        assertThrows(IllegalStateException.class, () -> product.decreaseStock(6));
        assertEquals(5, product.getStockQuantity());
    }

}
