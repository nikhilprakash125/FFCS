package com.example.studentservice.controller;

import com.example.studentservice.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final List<Student> studentList = new ArrayList<>();

    // Constructor to populate some dummy data
    public StudentController() {
        studentList.add(new Student("101", "Kaustubh Arora", "kaustubh.arora2022@vitstudent.ac.in"));
        studentList.add(new Student("102", "Bob Williams", "bob@university.com"));
        studentList.add(new Student("103", "Charlie Brown", "charlie@university.com"));
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentList;
    }

    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable String studentId) {
        return studentList.stream()
                .filter(student -> student.getId().equals(studentId))
                .findFirst()
                .orElse(null);
    }
}