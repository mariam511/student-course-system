package com.example.studentcourseapp.dto;

import lombok.Data;

@Data
public class StudentDto {
    private Long id;
    private String name;
    private int age;
    private String email;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}
