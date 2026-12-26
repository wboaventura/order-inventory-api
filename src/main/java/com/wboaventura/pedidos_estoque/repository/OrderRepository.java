package com.wboaventura.pedidos_estoque.repository;

import com.wboaventura.pedidos_estoque.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
