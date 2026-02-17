package org.example.entity;

import java.sql.Date;

public class Phone {
    private int id;
    private String name;
    private String brand;
    private int cost;
    private int camPix;
    private Date purchaseDate;

    public Phone(int id, String name, String brand, int cost, int camPix, Date purchaseDate) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.cost = cost;
        this.camPix = camPix;
        this.purchaseDate = purchaseDate;
    }

    public Phone(String name, String brand, int cost, int camPix, Date purchaseDate) {
        this.name = name;
        this.brand = brand;
        this.cost = cost;
        this.camPix = camPix;
        this.purchaseDate = purchaseDate;
    }

    public Phone() {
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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getCost() {
        return cost;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public int getCamPix() {
        return camPix;
    }

    public void setCamPix(int camPix) {
        this.camPix = camPix;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }


    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", cost=" + cost +
                ", camPix=" + camPix +
                ", purchaseDate='" + purchaseDate + '\'' +
                '}';
    }
}
