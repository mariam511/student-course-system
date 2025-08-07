package com.example.studentcourseapp.repository;
import com.example.studentcourseapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
