package org.example.service;

import org.example.dao.PersonDao;
import org.example.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class PersonServiceImpl implements PersonService{
    PersonDao personDao;

    public PersonServiceImpl(PersonDao personDao) {
        this.personDao = personDao;
    }

    public PersonDao getPersonDao() {
        return personDao;
    }

//    @Autowired
    public void setPersonDao(PersonDao personDao) {
        this.personDao = personDao;
    }

    @Override
    public List<Person> findAll() {
        return personDao.findAll();
    }

    @Override
    public Person findById(int id) {
        return personDao.findById(id);
    }

    @Override
    public void deleteById(int id) {
        personDao.deleteById(id);
    }

    @Override
    public List<Person> findByFnameContaining(String s) {
        return personDao.findByFnameContaining(s);
    }

    @Override
    public void addPerson(Person p) {
        personDao.addPerson(p);
    }

    @Override
    public List<Person> sortPersons() {
        return personDao.sortPersons();
    }

    @Override
    public Boolean isExistsById(int id) {
        return personDao.isExistsById(id);
    }
}
