package com.wboaventura.pedidos_estoque.controller;


import com.wboaventura.pedidos_estoque.dto.orders.OrderRequest;
import com.wboaventura.pedidos_estoque.dto.orders.OrderResponse;
import com.wboaventura.pedidos_estoque.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Tag(name = "Pedidos")
public class OrderController {

    private final OrderService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@RequestBody @Valid OrderRequest request) {
        return service.create(request);
    }

    @GetMapping
    public PagedModel<OrderResponse> list(Pageable pageable) {
        return new PagedModel<>(service.list(pageable));
    }

    @GetMapping("/{id}")
    public OrderResponse find(@PathVariable Long id) {
        return service.find(id);
    }

    @PatchMapping("/{id}/pay")
    public OrderResponse pay(@PathVariable Long id) {
        return service.pay(id);
    }

    @PatchMapping("/{id}/ship")
    public OrderResponse ship(@PathVariable Long id) {
        return service.ship(id);
    }

    @PatchMapping("/{id}/cancel")
    public OrderResponse cancel(@PathVariable Long id) {
        return service.cancel(id);
    }


}

