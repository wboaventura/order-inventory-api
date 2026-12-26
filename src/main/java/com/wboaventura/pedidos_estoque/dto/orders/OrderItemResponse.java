package com.wboaventura.pedidos_estoque.dto.orders;

import com.wboaventura.pedidos_estoque.entity.OrderItem;

import java.math.BigDecimal;

public record OrderItemResponse(

        Long ProductId,

        String ProductName,

        int quantity,

        BigDecimal unitPrice

) {

    public static OrderItemResponse from(OrderItem i) {

        return new OrderItemResponse(
                i.getProduct().getId(),
                i.getProduct().getName(),
                i.getQuantity(),
                i.getUnitPrice());
    }

}
