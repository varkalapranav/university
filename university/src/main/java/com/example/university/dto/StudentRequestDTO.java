package com.example.university.dto;

import lombok.Data;

@Data
public class StudentRequestDTO {

    private StudentDTO student;
    private EnrollmentDTO enrollment;

    @Data
    public static class StudentDTO {
        private String name;
    }

    @Data
    public static class EnrollmentDTO {
        private String grade;
        private CourseDTO course;

        @Data
        public static class CourseDTO {
            private String title;
            private InstructorDTO instructor;

            @Data
            public static class InstructorDTO {
                private String name;
            }
        }
    }
}
