package com.example.storefront.service;

import com.example.storefront.model.Product;
import java.util.List;

public interface ProductService {

    List<Product> getAllProducts(int page, int size);

    Product getProductById(int id);

    List<Product> getProductsByCategory(String category, int page, int size);

    Product addProduct(Product product);

    void updateProduct(int id, Product product);

    void deleteProduct(int id);

}