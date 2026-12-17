package com.programacion.distribuida.customers.dtos;

public class CustomerDto {

    private Integer id;
    private String name;
    private String email;

    public CustomerDto() {
    }

    public CustomerDto(
            Integer id,
            String name,
            String email
    ) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}