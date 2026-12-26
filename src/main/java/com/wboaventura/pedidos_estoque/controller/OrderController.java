package com.wboaventura.pedidos_estoque.controller;


import com.wboaventura.pedidos_estoque.docs.BadRequestDoc;
import com.wboaventura.pedidos_estoque.docs.ConflictDoc;
import com.wboaventura.pedidos_estoque.docs.NotFoundDoc;
import com.wboaventura.pedidos_estoque.dto.orders.OrderRequest;
import com.wboaventura.pedidos_estoque.dto.orders.OrderResponse;
import com.wboaventura.pedidos_estoque.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
    @Operation(summary = "Cria um pedido e baixa o estoque")
    @ApiResponse(responseCode = "201", description = "Criado")
    @BadRequestDoc
    @NotFoundDoc
    @ConflictDoc
    public OrderResponse create(@RequestBody @Valid OrderRequest request) {

        return service.create(request);
    }

    @GetMapping
    @Operation(summary = "Lista os pedidos")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    public PagedModel<OrderResponse> list(Pageable pageable) {
        return new PagedModel<>(service.list(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um pedido")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @NotFoundDoc
    public OrderResponse find(@PathVariable Long id) {

        return service.find(id);
    }

    @PatchMapping("/{id}/pay")
    @Operation(summary = "Marca o pedido como pago")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @NotFoundDoc
    @ConflictDoc
    public OrderResponse pay(@PathVariable Long id) {

        return service.pay(id);
    }

    @PatchMapping("/{id}/ship")
    @Operation(summary = "Marca o pedido como enviado")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @NotFoundDoc
    @ConflictDoc
    public OrderResponse ship(@PathVariable Long id) {

        return service.ship(id);
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "Cancela o pedido e devolve o estoque")
    @ApiResponse(responseCode = "200", description = "Sucesso")
    @NotFoundDoc
    @ConflictDoc
    public OrderResponse cancel(@PathVariable Long id) {

        return service.cancel(id);
    }


}

