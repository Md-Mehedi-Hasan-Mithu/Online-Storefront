package com.example.storefront.repository;

import com.example.storefront.model.Product;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.List;

@Component
public class ProductRepositoryImpl implements ProductRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    private final String baseUrl = "https://fakestoreapi.com/products";

    @Override
    public List<Product> findAll() {
        Product[] products = restTemplate.getForObject(baseUrl, Product[].class);
        return Arrays.asList(products);
    }

    @Override
    public Product findById(int id) {
        return restTemplate.getForObject(baseUrl + "/" + id, Product.class);
    }

    @Override
    public List<Product> findByCategory(String category) {
        Product[] products = restTemplate.getForObject(baseUrl + "/category/" + category, Product[].class);
        return Arrays.asList(products);
    }

    @Override
    public Product save(Product product) {
        return restTemplate.postForObject(baseUrl, product, Product.class);
    }

    @Override
    public void update(int id, Product product) {
        restTemplate.put(baseUrl + "/" + id, product);
    }

    @Override
    public void delete(int id) {
        restTemplate.delete(baseUrl + "/" + id);
    }

}