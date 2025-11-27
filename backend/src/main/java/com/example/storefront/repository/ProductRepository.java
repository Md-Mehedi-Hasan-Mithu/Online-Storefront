package com.example.storefront.repository;

import com.example.storefront.model.Product;
import java.util.List;

public interface ProductRepository {

    List<Product> findAll();

    Product findById(int id);

    List<Product> findByCategory(String category);

    Product save(Product product);

    void update(int id, Product product);

    void delete(int id);

}