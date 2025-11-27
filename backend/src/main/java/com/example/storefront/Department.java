package com.example.storefront;

// Duplicate of com.example.storefront.model.Department (the JPA entity) — kept as a plain
// class to prevent duplicate entity scanning. The actual entity used by JPA is in
// com.example.storefront.model.Department.
public class Department {

    private Long id;

    private String name;

    public Department() {}

    public Department(String name) {
        this.name = name;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

}