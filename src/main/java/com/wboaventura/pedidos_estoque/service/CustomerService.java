package com.wboaventura.pedidos_estoque.service;

import com.wboaventura.pedidos_estoque.dto.customer.CustomerRequest;
import com.wboaventura.pedidos_estoque.entity.Customer;
import com.wboaventura.pedidos_estoque.exception.ResourceNotFoundException;
import com.wboaventura.pedidos_estoque.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerRepository repository;

    public Customer create(CustomerRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new IllegalStateException("E-mail já cadastrado");
        }
        if (repository.existsByDocument(request.document())) {
            throw new IllegalStateException("Documento já cadastrado");
        }

        return repository.save(new Customer(
                request.name(),
                request.email(),
                request.document()));
    }

    @Transactional(readOnly = true)
    public Page<Customer> list(Pageable pageable) {

        return repository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Customer find(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
    }

}
