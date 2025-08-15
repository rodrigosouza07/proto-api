package com.course.cqrs.proto_api.models;

import java.sql.Date;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Person {
    
    private Long id;
    private String fullName;
    private String lastName;
    private Date birthDate;
    private Integer age;
}
