package org.example.ui;

import org.example.dao.ProductDao;
import org.example.dao.ProductDaoImpl;
import org.example.entity.Product;
import org.example.service.PhoneService;
import org.example.service.ProductService;
import org.example.service.ProductServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;
import java.util.Scanner;

@Configuration
@ComponentScan("org.example")
public class ProductInterface {

//    @Bean
//    public ProductDao prDao(){
//        return new ProductDaoImpl();
//    }
//
//    @Bean
//    public ProductService prSer(ProductDao prDao){
//        return new ProductServiceImpl(prDao);
//    }
    public static void main(String[] args) {
//        ApplicationContext ctxt = new ClassPathXmlApplicationContext("ApplicationContext.xml");
        ApplicationContext ctxt = new AnnotationConfigApplicationContext(ProductInterface.class);
        ProductService prs = ctxt.getBean(ProductService.class);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Choose 1)addProduct\n 2)UpdateProduct\n 3)deleteProduct\n 4)findById\n 5)GetAllProducts\n 6)sortByCostAsc\n" +
                    " 7)sortByCostDesc\n 8)filterByBrand\n 9)filterByCategory\n 10)searchByNameContains\n 11)filterByMinMaxCost\n 0)exit\n");
            System.out.print("Enter choice:");
            int n = sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1:
                    // Add Product
                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter product cost: ");
                    double cost = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter product brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Enter product category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter product rating: ");
                    int rating = sc.nextInt();
                    System.out.print("Enter discount percent: ");
                    int discountPercent = sc.nextInt();
                    sc.nextLine();
                    Product newProduct = new Product(name, cost, brand, category, rating, discountPercent);
                    prs.addProduct(newProduct);
                    System.out.println("Product added successfully!");
                    break;

                case 2:
                    // Update Product
                    System.out.print("Enter product ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new product name: ");
                    String updateName = sc.nextLine();
                    System.out.print("Enter new product cost: ");
                    double updateCost = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter new product brand: ");
                    String updateBrand = sc.nextLine();
                    System.out.print("Enter new product category: ");
                    String updateCategory = sc.nextLine();
                    System.out.print("Enter new product rating: ");
                    int updateRating = sc.nextInt();
                    System.out.print("Enter new discount percent: ");
                    int updateDiscountPercent = sc.nextInt();
                    sc.nextLine();
                    Product updateProduct = new Product(updateId, updateName, updateCost, updateBrand, updateCategory, updateRating, updateDiscountPercent);
                    prs.updateProduct(updateProduct);
                    System.out.println("Product updated successfully!");
                    break;

                case 3:
                    // Delete Product
                    System.out.print("Enter product ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    prs.deleteProduct(deleteId);
                    System.out.println("Product deleted successfully!");
                    break;

                case 4:
                    // Find by ID
                    System.out.print("Enter product ID to find: ");
                    int findId = sc.nextInt();
                    sc.nextLine();
                    Product foundProduct = prs.findById(findId);
                    if (foundProduct != null) {
                        System.out.println(foundProduct);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 5:
                    // Get All Products
                    List<Product> allProducts = prs.getAllProducts();
                    if (allProducts.isEmpty()) {
                        System.out.println("No products found!");
                    } else {
                        allProducts.forEach(System.out::println);
                    }
                    break;

                case 6:
                    // Sort by Cost Ascending
                    List<Product> sortedAsc = prs.sortByCostAsc();
                    if (sortedAsc.isEmpty()) {
                        System.out.println("No products found!");
                    } else {
                        System.out.println("Products sorted by cost (ascending):");
                        sortedAsc.forEach(System.out::println);
                    }
                    break;

                case 7:
                    // Sort by Cost Descending
                    List<Product> sortedDesc = prs.sortByCostDesc();
                    if (sortedDesc.isEmpty()) {
                        System.out.println("No products found!");
                    } else {
                        System.out.println("Products sorted by cost (descending):");
                        sortedDesc.forEach(System.out::println);
                    }
                    break;

                case 8:
                    // Filter by Brand
                    System.out.print("Enter brand name: ");
                    String filterBrand = sc.nextLine();
                    List<Product> brandProducts = prs.filterByBrand(filterBrand);
                    if (brandProducts.isEmpty()) {
                        System.out.println("No products found for brand: " + filterBrand);
                    } else {
                        brandProducts.forEach(System.out::println);
                    }
                    break;

                case 9:
                    // Filter by Category
                    System.out.print("Enter category name: ");
                    String filterCategory = sc.nextLine();
                    List<Product> categoryProducts = prs.filterByCategory(filterCategory);
                    if (categoryProducts.isEmpty()) {
                        System.out.println("No products found for category: " + filterCategory);
                    } else {
                        categoryProducts.forEach(System.out::println);
                    }
                    break;

                case 10:
                    // Search by Name Contains
                    System.out.print("Enter search keyword: ");
                    String keyword = sc.nextLine();
                    List<Product> searchResults = prs.searchByNameContains(keyword);
                    if (searchResults.isEmpty()) {
                        System.out.println("No products found containing: " + keyword);
                    } else {
                        searchResults.forEach(System.out::println);
                    }
                    break;

                case 11:
                    // Filter by Min-Max Cost
                    System.out.print("Enter minimum cost: ");
                    int minCost = sc.nextInt();
                    System.out.print("Enter maximum cost: ");
                    int maxCost = sc.nextInt();
                    sc.nextLine();
                    List<Product> rangeProducts = prs.filterByMinMaxCost(minCost, maxCost);
                    if (rangeProducts.isEmpty()) {
                        System.out.println("No products found in cost range: " + minCost + " - " + maxCost);
                    } else {
                        rangeProducts.forEach(System.out::println);
                    }
                    break;

                case 0:
                    // Exit
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
                    break;
            }
        }
    }
}
