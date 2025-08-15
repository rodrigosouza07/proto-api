package com.course.cqrs.proto_api.services.Impl;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.course.cqrs.proto_api.models.Person;
import com.course.cqrs.proto_api.services.PeopleService;
import com.github.javafaker.Faker;


@Service
public class PeopleServiceImpl implements PeopleService {
    
    private final List<Person> people = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);
    private final Faker faker = new Faker();
    
    @Override
    public List<Person> getPeople() {
        return new ArrayList<>(people);
    }

    @Override
    public Optional<Person> getPersonById(String id) {
        return people.stream()
                .filter(person -> person.getId().toString().equals(id))
                .findFirst();
    }

    @Override
    public Person creatPerson(Person person) {
        person.setId(idCounter.getAndIncrement());
        people.add(person);
        return person;
    }

    @Override
    public Person updatePerson(String id, Person person) {
        Optional<Person> existingPerson = getPersonById(id);
        if (existingPerson.isPresent()) {
            Person personToUpdate = existingPerson.get();
            personToUpdate.setFullName(person.getFullName());
            personToUpdate.setLastName(person.getLastName());
            personToUpdate.setBirthDate(person.getBirthDate());
            personToUpdate.setAge(person.getAge());
            return personToUpdate;
        }
        throw new RuntimeException("Person not found with id: " + id);
    }

    @Override
    public void deletePerson(String id) {
        people.removeIf(person -> person.getId().toString().equals(id));
    }
    
    @Override
    public List<Person> getPeopleByName(String name) {
        return people.stream()
                .filter(person -> person.getFullName().toLowerCase().contains(name.toLowerCase()) ||
                                person.getLastName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @Override
    public void generatePeople(Integer quantity) {
        for (int i = 0; i < quantity; i++) {
            LocalDate birthDate = faker.date().birthday(18, 80).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            Person person = Person.builder()
                    .id(idCounter.getAndIncrement())
                    .fullName(faker.name().firstName())
                    .lastName(faker.name().lastName())
                    .birthDate(Date.valueOf(birthDate))
                    .age(calculateAge(birthDate))
                    .build();
            people.add(person);
        }
    }
    
    private Integer calculateAge(LocalDate birthDate) {
        return LocalDate.now().getYear() - birthDate.getYear();
    }
}
