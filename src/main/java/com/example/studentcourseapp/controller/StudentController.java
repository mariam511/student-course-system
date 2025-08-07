package com.example.studentcourseapp.controller;

import com.example.studentcourseapp.dto.StudentDto;
import com.example.studentcourseapp.entity.Student;
import com.example.studentcourseapp.repository.StudentRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepo;
    public StudentController(StudentRepository studentRepo){
        this.studentRepo=studentRepo;
    }
    @PostMapping
    public Student createStudent(@RequestBody StudentDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setAge(studentDto.getAge());
        student.setEmail(studentDto.getEmail());
        return studentRepo.save(student);
    }
}
