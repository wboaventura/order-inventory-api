package com.wboaventura.pedidos_estoque.repository;

import com.wboaventura.pedidos_estoque.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByEmail(String email);

    boolean existsByDocument(String document);

}
