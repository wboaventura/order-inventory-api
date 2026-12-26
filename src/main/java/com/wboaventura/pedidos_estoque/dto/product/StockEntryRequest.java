package com.wboaventura.pedidos_estoque.dto.product;

import jakarta.validation.constraints.Positive;

public record StockEntryRequest(

        @Positive
        int quantity

) {
}
