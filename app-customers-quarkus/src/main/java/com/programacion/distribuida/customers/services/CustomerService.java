package com.programacion.distribuida.customers.services;

import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.CustomerDto;

import java.util.List;

public interface CustomerService {

    List<CustomerDto> findAll();

    List<BookDto> findAvailableBooks();
}