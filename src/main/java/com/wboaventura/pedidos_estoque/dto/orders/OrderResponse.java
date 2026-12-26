package com.wboaventura.pedidos_estoque.dto.orders;

import com.wboaventura.pedidos_estoque.entity.Order;
import com.wboaventura.pedidos_estoque.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(

        Long id,

        Long customerId,

        OrderStatus status,

        BigDecimal total,

        LocalDateTime createdAt, List<OrderItemResponse> items

) {

    public static OrderResponse from(Order o) {

        return new OrderResponse(
                o.getId(),
                o.getCustomer().getId(),
                o.getStatus(),
                o.getTotal(),
                o.getCreatedAt(),
                o.getItems().stream().map(OrderItemResponse::from).toList());
    }

}
