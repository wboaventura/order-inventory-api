package com.wboaventura.pedidos_estoque.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;

    private String name;

    private BigDecimal price;

    private int stockQuantity;

    private boolean active = true;

    @Version
    private Long version;

    public Product(String sku, String name, BigDecimal price, int stockQuantity) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void decreaseStock(int quantitty) {
        if (quantitty <= 0 || quantitty > stockQuantity) {
            throw new IllegalStateException("Estoque insuficiente para o produto " + sku);
        }
        stockQuantity -= quantitty;
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        stockQuantity+= quantity;
    }

    public void update(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public void deactivate() {
        this.active = false;
    }

}
