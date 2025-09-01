package com.example.courseservice.controller;

import com.example.courseservice.model.Course;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final List<Course> courseList = new ArrayList<>();

    // Constructor to populate some dummy data
    public CourseController() {
        courseList.add(new Course("1", "CSE101", "Introduction to Programming", 4, 150));
        courseList.add(new Course("2", "MAT202", "Calculus and Linear Algebra", 4, 200));
        courseList.add(new Course("3", "PHY111", "Engineering Physics", 3, 180));
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseList;
    }

    @GetMapping("/{courseId}")
    public Course getCourseById(@PathVariable String courseId) {
        return courseList.stream()
                .filter(course -> course.getId().equals(courseId))
                .findFirst()
                .orElse(null); // In a real app, you'd handle "not found" better
    }
}