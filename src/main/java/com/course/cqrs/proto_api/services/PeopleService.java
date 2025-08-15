package com.course.cqrs.proto_api.services;

import java.util.List;
import java.util.Optional;

import com.course.cqrs.proto_api.models.Person;

public interface PeopleService {

    List<Person> getPeople();

    Optional<Person> getPersonById(String id); 

    Person creatPerson(Person person);

    Person updatePerson(String id, Person person);

     void deletePerson(String id);
     
     List<Person> getPeopleByName(String name);

    void generatePeople(Integer quantity);
}
