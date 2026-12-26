package com.wboaventura.pedidos_estoque.dto.product;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductUpdateRequest(

        @NotBlank
        @Size(max = 150)
        String name,

        @NotNull
        @Positive
        @Digits(integer = 10, fraction = 2)
        BigDecimal price

) {
}
