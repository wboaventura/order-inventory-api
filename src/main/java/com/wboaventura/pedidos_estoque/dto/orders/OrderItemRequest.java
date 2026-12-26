package com.wboaventura.pedidos_estoque.dto.orders;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record OrderItemRequest(

        @NotBlank
        Long productId,

        @Positive
        int quantity

) {
}
