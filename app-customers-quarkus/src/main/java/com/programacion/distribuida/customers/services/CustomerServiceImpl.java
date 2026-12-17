package com.programacion.distribuida.customers.services;

import com.programacion.distribuida.customers.clients.BookRestClient;
import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.CustomerDto;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@ApplicationScoped
public class CustomerServiceImpl implements CustomerService {

    private final BookRestClient bookRestClient;

    @Inject
    public CustomerServiceImpl(
            @RestClient BookRestClient bookRestClient
    ) {
        this.bookRestClient = bookRestClient;
    }

    @Override
    public List<CustomerDto> findAll() {

        return List.of(
                new CustomerDto(
                        1,
                        "Cliente 1",
                        "cliente1@example.com"
                ),
                new CustomerDto(
                        2,
                        "Cliente 2",
                        "cliente2@example.com"
                )
        );
    }

    @Override
    public List<BookDto> findAvailableBooks() {

        return bookRestClient.findAll();
    }
}