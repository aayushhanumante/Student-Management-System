package com.student.student_api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private com.student.student_api.entity.AttendanceStatus status;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private com.student.student_api.entity.Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private com.student.student_api.entity.Course course;
}