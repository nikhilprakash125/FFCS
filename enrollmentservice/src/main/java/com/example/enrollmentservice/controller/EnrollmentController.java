package com.example.enrollmentservice.controller;

import com.example.enrollmentservice.model.Enrollment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private RestTemplate restTemplate;

    // Dummy data: student "101" is enrolled in courses "1" and "3"
    private final Enrollment sampleEnrollment = new Enrollment("101", Arrays.asList("1", "3"));

    @GetMapping("/{studentId}")
    public Map<String, Object> getEnrollmentDetails(@PathVariable String studentId) {
        // For this example, we only respond if the requested ID is "101"
        if (!studentId.equals(sampleEnrollment.getStudentId())) {
            return Map.of("error", "Student not found");
        }

        // 1. Get Student details from studentservice
        Object student = restTemplate.getForObject("http://localhost:8081/students/" + studentId, Object.class);

        // 2. Get Course details for each courseId from courseservice
        List<Object> courses = sampleEnrollment.getCourseIds().stream()
                .map(courseId -> restTemplate.getForObject("http://localhost:8080/courses/" + courseId, Object.class))
                .toList();

        // 3. Combine the information
        return Map.of(
                "student", student,
                "enrolledCourses", courses
        );
    }
}