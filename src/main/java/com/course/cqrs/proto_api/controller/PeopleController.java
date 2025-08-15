package com.course.cqrs.proto_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.course.cqrs.proto_api.models.Person;
import com.course.cqrs.proto_api.services.PeopleService;

@RestController
@RequestMapping("/people")
public class PeopleController {
    
    @Autowired
    private PeopleService peopleService;

    @GetMapping
    public ResponseEntity<List<Person>> getAllPeople() {
        List<Person> people = peopleService.getPeople();
        return ResponseEntity.ok(people);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable String id) {
        Optional<Person> person = peopleService.getPersonById(id);
        return person.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Person>> getPeopleByName(@RequestParam String name) {
        List<Person> people = peopleService.getPeopleByName(name);
        return ResponseEntity.ok(people);
    }

    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person createdPerson = peopleService.creatPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPerson);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable String id, @RequestBody Person person) {
        try {
            Person updatedPerson = peopleService.updatePerson(id, person);
            return ResponseEntity.ok(updatedPerson);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable String id) {
        peopleService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/generate/{quantity}")
    public ResponseEntity<String> generatePeople(@RequestParam(defaultValue = "10") Integer quantity) {
        peopleService.generatePeople(quantity);
        return ResponseEntity.ok("Generated " + quantity + " people successfully");
    }

    

    @GetMapping("/version")
    public String getApiVersion(){
        return "v1.0.0";    
    }
}
