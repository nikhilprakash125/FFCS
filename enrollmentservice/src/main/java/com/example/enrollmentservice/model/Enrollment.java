package com.example.enrollmentservice.model;

import java.util.List;

public class Enrollment {

    private String studentId;
    private List<String> courseIds;

    public Enrollment() {
    }

    public Enrollment(String studentId, List<String> courseIds) {
        this.studentId = studentId;
        this.courseIds = courseIds;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<String> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<String> courseIds) {
        this.courseIds = courseIds;
    }
}