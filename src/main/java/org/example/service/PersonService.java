package org.example.service;

import org.example.entity.Person;

import java.util.List;

public interface PersonService {
    List<Person> findAll();
    Person findById(int id);
    void deleteById(int id);
    List<Person> findByFnameContaining(String s);
    void addPerson(Person p);
    List<Person> sortPersons();
    Boolean isExistsById(int id);
}
