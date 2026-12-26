package com.wboaventura.pedidos_estoque.controller;

import com.wboaventura.pedidos_estoque.docs.BadRequestDoc;
import com.wboaventura.pedidos_estoque.docs.ConflictDoc;
import com.wboaventura.pedidos_estoque.docs.NotFoundDoc;
import com.wboaventura.pedidos_estoque.dto.product.ProductRequest;
import com.wboaventura.pedidos_estoque.dto.product.ProductResponse;
import com.wboaventura.pedidos_estoque.dto.product.ProductUpdateRequest;
import com.wboaventura.pedidos_estoque.dto.product.StockEntryRequest;
import com.wboaventura.pedidos_estoque.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
    @Operation(summary = "Cadastra um produto")
    @ApiResponse(responseCode = "201", description = "Criado")
    @BadRequestDoc
    @ConflictDoc
    public ProductResponse create(@RequestBody @Valid ProductRequest request) {

        return ProductResponse.from(service.create(request));
    }

    @GetMapping
    @Operation(summary = "Lista os produtos ativos")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    public PagedModel<ProductResponse> list(Pageable pageable) {

        return new PagedModel<>(service.list(pageable).map(ProductResponse::from));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um produto")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @NotFoundDoc
    public ProductResponse find(@PathVariable Long id) {

        return ProductResponse.from(service.find(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza nome e preço")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @BadRequestDoc
    @NotFoundDoc
    @ConflictDoc
    public ProductResponse update(@PathVariable Long id, @RequestBody @Valid ProductUpdateRequest request) {

        return ProductResponse.from(service.update(id, request));
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Dá entrada no estoque")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @BadRequestDoc
    @NotFoundDoc
    @ConflictDoc
    public ProductResponse addStock(@PathVariable Long id, @RequestBody @Valid StockEntryRequest request) {

        return ProductResponse.from(service.addStock(id, request.quantity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Desativa um produto")
    @ApiResponse(responseCode = "204", description = "Sem conteúdo")
    @NotFoundDoc
    public void deactivate(@PathVariable Long id) {
        service.deactivate(id);
    }


}
