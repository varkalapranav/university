package com.example.university.controller;

import com.example.university.dto.StudentRequestDTO;
import com.example.university.entity.Enrollment;
import com.example.university.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/new-student")
    public Enrollment enrollNewStudent(@RequestBody StudentRequestDTO request) {
        return enrollmentService.enrollNewStudentWithCourseAndInstructor(request);
    }
}
