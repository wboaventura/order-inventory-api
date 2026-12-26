package com.wboaventura.pedidos_estoque.controller;

import com.wboaventura.pedidos_estoque.docs.BadRequestDoc;
import com.wboaventura.pedidos_estoque.docs.ConflictDoc;
import com.wboaventura.pedidos_estoque.docs.NotFoundDoc;
import com.wboaventura.pedidos_estoque.dto.customer.CustomerRequest;
import com.wboaventura.pedidos_estoque.dto.customer.CustomerResponse;
import com.wboaventura.pedidos_estoque.service.CustomerService;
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
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Tag(name = "Clientes")
public class CustomerController {

    private final CustomerService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastra um cliente")
    @ApiResponse(responseCode = "201", description = "Criado")
    @BadRequestDoc
    @ConflictDoc
    public ResponseEntity<CustomerResponse> create(@RequestBody @Valid CustomerRequest request) {

        return ResponseEntity.ok(CustomerResponse.from(service.create(request)));
    }

    @GetMapping
    @Operation(summary = "Lista os clientes")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    public PagedModel<CustomerResponse> list(Pageable pageable) {

        return new PagedModel<>(service.list(pageable).map(CustomerResponse::from));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um cliente")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @NotFoundDoc
    public  ResponseEntity<CustomerResponse> find(@PathVariable Long id) {

        return ResponseEntity.ok(CustomerResponse.from(service.find(id)));
    }

}
