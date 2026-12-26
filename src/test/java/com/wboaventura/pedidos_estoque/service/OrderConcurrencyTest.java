package com.wboaventura.pedidos_estoque.service;


import com.wboaventura.pedidos_estoque.dto.orders.*;
import com.wboaventura.pedidos_estoque.entity.Customer;
import com.wboaventura.pedidos_estoque.entity.Product;
import com.wboaventura.pedidos_estoque.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class OrderConcurrencyTest {

    @Autowired OrderService service;
    @Autowired OrderRepository orders;
    @Autowired ProductRepository products;
    @Autowired CustomerRepository customers;

    @Test
    void naoVendeAMesmaUnidadeDuasVezes() throws Exception {
        long unique = System.nanoTime();
        Product product = products.save(
                new Product("T-" + unique, "Última unidade", BigDecimal.TEN, 1));
        Customer customer = customers.save(new Customer(
                "Teste", unique + "@teste.com", String.format("%011d", unique % 100_000_000_000L)));
        var request = new OrderRequest(customer.getId(),
                List.of(new OrderItemRequest(product.getId(), 1)));

        var start = new CountDownLatch(1);
        List<Long> created = new ArrayList<>();
        try (var pool = Executors.newFixedThreadPool(2)) {
            Callable<OrderResponse> task = () -> {
                start.await();
                return service.create(request);
            };
            var futures = List.of(pool.submit(task), pool.submit(task));
            start.countDown();

            for (var future : futures) {
                try {
                    created.add(future.get(10, TimeUnit.SECONDS).id());
                } catch (ExecutionException expected) {
                    // um dos pedidos deve falhar
                }
            }

            assertEquals(1, created.size());
            assertEquals(0, products.findById(product.getId()).orElseThrow().getStockQuantity());
        } finally {
            created.forEach(orders::deleteById);
            products.deleteById(product.getId());
            customers.deleteById(customer.getId());
        }
    }


}
