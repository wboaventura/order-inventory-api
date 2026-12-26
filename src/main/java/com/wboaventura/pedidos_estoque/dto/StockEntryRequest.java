package com.wboaventura.pedidos_estoque.dto;

import jakarta.validation.constraints.Positive;

public record StockEntryRequest(

        @Positive
        int quantity

) {
}
