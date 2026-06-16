package com.student.student_api.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "courses")
public class Courses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String courseCode;

    @Column(nullable = false)
    private String title;

    private int credits;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Enrollments> enrollments;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Attendance> attendanceRecords;

    public Courses() {}
}