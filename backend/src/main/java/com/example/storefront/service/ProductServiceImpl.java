package com.example.storefront.service;

import com.example.storefront.model.Product;
import com.example.storefront.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts(int page, int size) {
        List<Product> products = productRepository.findAll();
        int start = page * size;
        int end = Math.min(start + size, products.size());
        return products.subList(start, end);
    }

    @Override
    public Product getProductById(int id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getProductsByCategory(String category, int page, int size) {
        List<Product> products = productRepository.findByCategory(category);
        int start = page * size;
        int end = Math.min(start + size, products.size());
        return products.subList(start, end);
    }

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void updateProduct(int id, Product product) {
        productRepository.update(id, product);
    }

    @Override
    public void deleteProduct(int id) {
        productRepository.delete(id);
    }

}