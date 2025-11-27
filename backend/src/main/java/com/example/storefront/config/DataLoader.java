package com.example.storefront.config;

import com.example.storefront.model.Department;
import com.example.storefront.model.Role;
import com.example.storefront.model.User;
import com.example.storefront.repository.DepartmentRepository;
import com.example.storefront.repository.RoleRepository;
import com.example.storefront.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (departmentRepository.count() == 0) {
            Department dept = new Department("IT");
            departmentRepository.save(dept);

            Role role = new Role("ROLE_ADMIN", dept);
            roleRepository.save(role);

            User user = new User("admin", passwordEncoder.encode("password"), dept);
            user.getRoles().add(role);
            userRepository.save(user);
        }
    }

}