package com.example.studentcourseapp.dto;

import lombok.Data;

@Data
public class CourseDto {
    private Long id;
    private String name;
    private String description;
    private int categoryId;

}
