package com.wboaventura.pedidos_estoque.entity;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    private final Product product = new Product("ABC-1", "Teclado", new BigDecimal("100.00"), 5);
    private final Order order = new Order(new Customer("Ana", "ana@teste.com", "12345678909"));

    @Test
    void adicionarItemBaixaEstoqueESomaTotal() {
        order.addItem(product, 2);

        assertEquals(3, product.getStockQuantity());
        assertEquals(new BigDecimal("200.00"), order.getTotal());
    }

    @Test
    void cancelarDevolveEstoqueUmaUnicaVez() {
        order.addItem(product, 2);
        order.cancel();

        assertEquals(5, product.getStockQuantity());
        assertThrows(IllegalStateException.class, order::cancel);
    }

    @Test
    void naoEnviaPedidoSemPagamento() {
        assertThrows(IllegalStateException.class, order::ship);
    }


}
