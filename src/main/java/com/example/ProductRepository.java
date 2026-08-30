package com.example;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class ProductRepository {
    private final Map<Integer, Product> products = new HashMap<>();

    public ProductRepository() {
        products.put(1, new Product(1, "Product 1", "Description 1", 100));
        products.put(2, new Product(2, "Product 2", "Description 2", 200));
        products.put(3, new Product(3, "Product 3", "Description 3", 300));
        products.put(4, new Product(4, "Product 4", "Description 4", 400));
        products.put(5, new Product(5, "Product 5", "Description 5", 500));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public Product getProductById(int id) {
        return products.get(id);
    }

    public Product addProduct(Product product) {
        if (!products.containsKey(product.getId())) {
            products.put(product.getId(), product);
        }
        return product;
    }

    public boolean deleteProduct(int id) {
        return products.remove(id) != null;
    }

    public boolean updateProduct(Product product) {
        return products.replace(product.getId(), product) != null;
    }
}