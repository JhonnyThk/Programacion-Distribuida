package com.programacion.distribuida.customers.clients;

import com.programacion.distribuida.customers.dtos.BookDto;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-books")
public interface BookRestClient {

    @GET
    List<BookDto> findAll();
}