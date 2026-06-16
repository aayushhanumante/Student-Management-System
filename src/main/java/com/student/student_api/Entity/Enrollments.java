package com.student.student_api.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
@Table(name = "enrollments")
public class Enrollments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private com.student.student_api.entity.Student student;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Courses course;

    private LocalDate enrollmentDate;
    private String grade;

    public Enrollments() {}

}