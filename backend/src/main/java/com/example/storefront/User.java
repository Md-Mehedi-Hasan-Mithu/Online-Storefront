package com.example.storefront;

import java.util.HashSet;
import java.util.Set;

// Duplicate of com.example.storefront.model.User — plain placeholder to avoid duplicate JPA
// entity mapping. The actual JPA entity is in com.example.storefront.model.User.
public class User {

    private Long id;

    private String username;

    private String password;

    private Department department;

    private Set<Role> roles = new HashSet<>();

    public User() {}

    public User(String username, String password, Department department) {
        this.username = username;
        this.password = password;
        this.department = department;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public Department getDepartment() { return department; }

    public void setDepartment(Department department) { this.department = department; }

    public Set<Role> getRoles() { return roles; }

    public void setRoles(Set<Role> roles) { this.roles = roles; }

}