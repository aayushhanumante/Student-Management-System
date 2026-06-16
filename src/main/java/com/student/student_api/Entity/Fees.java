package com.student.student_api.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
@Table(name = "fees")
public class Fees {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private com.student.student_api.entity.Student student;

    private double totalAmount;
    private double amountPaid;
    private LocalDate dueDate;
    private String status;

    public Fees() {}
}