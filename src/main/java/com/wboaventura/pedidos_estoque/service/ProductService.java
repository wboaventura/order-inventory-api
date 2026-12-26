package com.wboaventura.pedidos_estoque.service;

import com.wboaventura.pedidos_estoque.dto.product.ProductRequest;
import com.wboaventura.pedidos_estoque.dto.product.ProductUpdateRequest;
import com.wboaventura.pedidos_estoque.entity.Product;
import com.wboaventura.pedidos_estoque.exception.ResourceNotFoundException;
import com.wboaventura.pedidos_estoque.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository repository;

    public Product create(ProductRequest request) {

        if (repository.existsBySku(request.sku())) {
            throw new IllegalStateException("SKU já cadastrado");
        }

        return repository.save(new Product(
                request.sku(),
                request.name(),
                request.price(),
                request.stockQuantity()));
    }

    @Transactional(readOnly = true)
    public Page<Product> list(Pageable pageable) {

        return repository.findByActiveTrue(pageable);
    }

    @Transactional(readOnly = true)
    public Product find(Long id) {

        return repository.findById(id)
                .filter(Product::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
    }

    public Product update(Long id, ProductUpdateRequest request) {
        Product product = find(id);
        product.update(request.name(), request.price());

        return product;
    }

    public Product addStock(Long id, int quantity) {
        Product product = find(id);
        product.increaseStock(quantity);

        return product;
    }

    public void deactivate(Long id) {
        find(id).deactivate();
    }

}
