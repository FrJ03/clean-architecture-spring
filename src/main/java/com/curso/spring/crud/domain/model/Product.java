package com.curso.spring.crud.domain.model;

public class Product {
    private Long id;
    private String name;
    private String price;
    private String description;

    public Product() {
    }

    public Product(Long id, String name, String description, String price) {
        this.description = description;
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Product(String name, String description, String price) {
        this.description = description;
        this.name = name;
        this.price = price;
    }

    public Product(Long id) {
        this.id = id;
    }

    public Product(String name2, String description2, Long price2) {
        //TODO Auto-generated constructor stub
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
