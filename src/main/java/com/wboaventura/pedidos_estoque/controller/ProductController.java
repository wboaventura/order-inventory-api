package com.wboaventura.pedidos_estoque.controller;

import com.wboaventura.pedidos_estoque.dto.product.ProductRequest;
import com.wboaventura.pedidos_estoque.dto.product.ProductResponse;
import com.wboaventura.pedidos_estoque.dto.product.ProductUpdateRequest;
import com.wboaventura.pedidos_estoque.dto.product.StockEntryRequest;
import com.wboaventura.pedidos_estoque.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Produtos")
public class ProductController {

    private final ProductService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ProductResponse> create(@RequestBody @Valid ProductRequest request) {

        return ResponseEntity.ok(ProductResponse.from(service.create(request)));
    }

    @GetMapping
    public PagedModel<ProductResponse> list(Pageable pageable) {

        return new PagedModel<>(service.list(pageable).map(ProductResponse::from));
    }

    @GetMapping("/{id}")
    public ProductResponse find(@PathVariable Long id) {

        return ProductResponse.from(service.find(id));
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id,
                                  @RequestBody @Valid ProductUpdateRequest request) {

        return ProductResponse.from(service.update(id, request));
    }

    @PatchMapping("/{id}/stock")
    public ProductResponse addStock(@PathVariable Long id,
                                    @RequestBody @Valid StockEntryRequest request) {

        return ProductResponse.from(service.addStock(id,request.quantity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable Long id) {
        service.deactivate(id);
    }

}
