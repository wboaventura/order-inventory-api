package com.wboaventura.pedidos_estoque.dto.customer;

import com.wboaventura.pedidos_estoque.entity.Customer;

public record CustomerResponse(

        Long id,

        String name,

        String email,

        String document

) {

    public static  CustomerResponse from(Customer c) {

        return new CustomerResponse(
                c.getId(),
                c.getName(),
                c.getEmail(),
                c.getDocument());
    }

}
