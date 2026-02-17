package org.example.service;

import org.example.entity.Phone;

import java.util.List;

public interface PhoneService {
    void addPhone(Phone ph);
    void removePhone(int id);
    List<Phone> displayPhones();
    Phone findByPhoneId(int id);
    List<Phone> sortByPrice();
    List<Phone> sortByPriceDesc();
    List<Phone> sortByName();
    List<Phone> sortByNameDesc();
    List<Phone> sortByBrand();
    List<Phone> sortByBrandDesc();
    List<Phone> sortByPurchaseDate();
    List<Phone> filterByBrand(String brand);
    List<Phone> filterByName(String model);
}
