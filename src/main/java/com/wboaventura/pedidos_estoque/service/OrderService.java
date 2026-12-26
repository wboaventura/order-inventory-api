package com.wboaventura.pedidos_estoque.service;


import com.wboaventura.pedidos_estoque.dto.orders.OrderRequest;
import com.wboaventura.pedidos_estoque.dto.orders.OrderResponse;
import com.wboaventura.pedidos_estoque.entity.Order;
import com.wboaventura.pedidos_estoque.exception.ResourceNotFoundException;
import com.wboaventura.pedidos_estoque.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository repository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderResponse create(OrderRequest request) {
        Order order = new Order(customerService.find(request.customerId()));
        request.items().forEach(item ->
                order.addItem(productService.find(item.productId()), item.quantity()));
        return OrderResponse.from(repository.save(order));
    }

    @Transactional(readOnly = true)
    public Page<OrderResponse> list(Pageable pageable) {
        return repository.findAll(pageable).map(OrderResponse::from);
    }

    @Transactional(readOnly = true)
    public OrderResponse find(Long id) {
        return OrderResponse.from(get(id));
    }

    public OrderResponse pay(Long id) {
        Order order = get(id);
        order.pay();
        return OrderResponse.from(order);
    }

    public OrderResponse ship(Long id) {
        Order order = get(id);
        order.ship();
        return OrderResponse.from(order);
    }

    public OrderResponse cancel(Long id) {
        Order order = get(id);
        order.cancel();
        return OrderResponse.from(order);
    }

    private Order get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado"));
    }

}
