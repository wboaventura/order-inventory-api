package com.wboaventura.pedidos_estoque.controller;

import com.wboaventura.pedidos_estoque.dto.customer.CustomerRequest;
import com.wboaventura.pedidos_estoque.dto.customer.CustomerResponse;
import com.wboaventura.pedidos_estoque.service.CustomerService;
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
    public ResponseEntity<CustomerResponse> create(@RequestBody @Valid CustomerRequest request) {

        return ResponseEntity.ok(CustomerResponse.from(service.create(request)));
    }

    @GetMapping
    public PagedModel<CustomerResponse> list(Pageable pageable) {

        return new PagedModel<>(service.list(pageable).map(CustomerResponse::from));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<CustomerResponse> find(@PathVariable Long id) {

        return ResponseEntity.ok(CustomerResponse.from(service.find(id)));
    }

}
