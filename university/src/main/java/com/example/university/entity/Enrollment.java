package com.example.university.entity;

import com.example.university.entity.Course;
import com.example.university.entity.Student;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many enrollments can belong to one student
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // Many enrollments can belong to one course
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    // Extra data for enrollment
    private LocalDate enrollmentDate;
    private String grade;
}
