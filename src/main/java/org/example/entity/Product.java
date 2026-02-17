package org.example.entity;

public class Product {
    private int id;
    private String name;
    private double cost;
    private String brand;
    private String category;
    private int rating;
    private int discountPercent;

    public Product(int id, String name, double cost, String brand, String category, int rating, int discountPercent) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercent = discountPercent;
    }

    public Product(String name, double cost, String brand, String category, int rating, int discountPercent) {
        this.name = name;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercent = discountPercent;
    }

    public Product() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(int discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cost=" + cost +
                ", brand='" + brand + '\'' +
                ", category='" + category + '\'' +
                ", rating=" + rating +
                ", discountPercent=" + discountPercent +
                '}';
    }
}
