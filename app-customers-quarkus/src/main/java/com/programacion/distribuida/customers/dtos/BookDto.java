package com.programacion.distribuida.customers.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class BookDto {

    private String isbn;
    private String title;
    private BigDecimal price;
    private List<Map<String, Object>> authors;

    public BookDto() {
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<Map<String, Object>> getAuthors() {
        return authors;
    }

    public void setAuthors(
            List<Map<String, Object>> authors
    ) {
        this.authors = authors;
    }
}