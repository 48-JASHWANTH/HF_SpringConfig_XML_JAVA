package org.example.service;

import org.example.dao.ProductDao;
import org.example.entity.Product;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductServiceImpl implements ProductService{

    ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    public ProductDao getProductDao() {
        return productDao;
    }

    public void setProductDao(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public void addProduct(Product p) {
        productDao.addProduct(p);
    }

    @Override
    public void updateProduct(Product p) {
        productDao.updateProduct(p);
    }

    @Override
    public void deleteProduct(int id) {
        productDao.deleteProduct(id);
    }

    @Override
    public Product findById(int id) {
        return productDao.findById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productDao.getAllProducts();
    }

    @Override
    public List<Product> sortByCostAsc() {
        return productDao.sortByCostAsc();
    }

    @Override
    public List<Product> sortByCostDesc() {
        return productDao.sortByCostDesc();
    }

    @Override
    public List<Product> filterByBrand(String brand) {
        return productDao.filterByBrand(brand);
    }

    @Override
    public List<Product> filterByCategory(String category) {
        return productDao.filterByCategory(category);
    }

    @Override
    public List<Product> searchByNameContains(String keyword) {
        return productDao.searchByNameContains(keyword);
    }

    @Override
    public List<Product> filterByMinMaxCost(int min, int max) {
        return productDao.filterByMinMaxCost(min, max);
    }
}
