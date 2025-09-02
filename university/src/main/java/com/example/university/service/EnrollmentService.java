package com.example.university.service;

import com.example.university.dto.StudentRequestDTO;
import com.example.university.entity.Course;
import com.example.university.entity.Enrollment;
import com.example.university.entity.Instructor;
import com.example.university.entity.Student;
import com.example.university.repo.CourseRepository;
import com.example.university.repo.EnrollmentRepository;
import com.example.university.repo.InstructorRepository;
import com.example.university.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EnrollmentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment enrollNewStudentWithCourseAndInstructor(StudentRequestDTO request) {
        // 1. Save Instructor
        String instructorName = request.getEnrollment().getCourse().getInstructor().getName();
        Instructor instructor = new Instructor();
        instructor.setName(instructorName);
        instructor = instructorRepository.save(instructor);

        // 2. Save Course
        String courseTitle = request.getEnrollment().getCourse().getTitle();
        Course course = new Course();
        course.setTitle(courseTitle);
        course.setInstructor(instructor);
        course = courseRepository.save(course);

        // 3. Save Student
        String studentName = request.getStudent().getName();
        Student student = new Student();
        student.setName(studentName);
        student = studentRepository.save(student);

        // 4. Save Enrollment
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setGrade(request.getEnrollment().getGrade());
        enrollment.setEnrollmentDate(LocalDate.now());

        return enrollmentRepository.save(enrollment);
    }
}
