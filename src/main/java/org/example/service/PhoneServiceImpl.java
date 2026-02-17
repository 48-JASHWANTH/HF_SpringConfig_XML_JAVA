package org.example.service;

import org.example.dao.PhoneDao;
import org.example.entity.Phone;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PhoneServiceImpl implements PhoneService{
    PhoneDao phoneDao;

    public PhoneServiceImpl(PhoneDao phoneDao) {
        this.phoneDao = phoneDao;
    }

    public PhoneDao getPhoneDao() {
        return phoneDao;
    }

    public void setPhoneDao(PhoneDao phoneDao) {
        this.phoneDao = phoneDao;
    }

    @Override
    public void addPhone(Phone ph) {
        phoneDao.addPhone(ph);
    }

    @Override
    public void removePhone(int id) {
        phoneDao.removePhone(id);
    }

    @Override
    public List<Phone> displayPhones() {
        return phoneDao.displayPhones();
    }

    @Override
    public Phone findByPhoneId(int id) {
        return phoneDao.findByPhoneId(id);
    }

    @Override
    public List<Phone> sortByPrice() {
        return phoneDao.sortByPrice();
    }

    @Override
    public List<Phone> sortByPriceDesc() {
        return phoneDao.sortByPriceDesc();
    }

    @Override
    public List<Phone> sortByName() {
        return phoneDao.sortByName();
    }

    @Override
    public List<Phone> sortByNameDesc() {
        return phoneDao.sortByNameDesc();
    }

    @Override
    public List<Phone> sortByBrand() {
        return phoneDao.sortByBrand();
    }

    @Override
    public List<Phone> sortByBrandDesc() {
        return phoneDao.sortByBrandDesc();
    }

    @Override
    public List<Phone> sortByPurchaseDate() {
        return phoneDao.sortByPurchaseDate();
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        return phoneDao.filterByBrand(brand);
    }

    @Override
    public List<Phone> filterByName(String model) {
        return phoneDao.filterByName(model);
    }
}
