package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.CustomerDto;
import com.programacion.distribuida.customers.services.CustomerService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/customers")
@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
public class CustomerRest {

    private final CustomerService customerService;

    @Inject
    public CustomerRest(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GET
    public List<CustomerDto> findAll() {

        return customerService.findAll();
    }

    @GET
    @Path("/books")
    public List<BookDto> findAvailableBooks() {

        return customerService.findAvailableBooks();
    }
}