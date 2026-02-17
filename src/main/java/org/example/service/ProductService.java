package org.example.service;

import org.example.entity.Product;

import java.util.List;

public interface ProductService {
    void addProduct(Product p);
    void updateProduct(Product p);
    void deleteProduct(int id);
    Product findById(int id);
    List<Product> getAllProducts();
    List<Product> sortByCostAsc();
    List<Product> sortByCostDesc();
    List<Product> filterByBrand(String brand);
    List<Product> filterByCategory(String category);
    List<Product> searchByNameContains(String keyword);
    List<Product> filterByMinMaxCost(int min,int max);
}
