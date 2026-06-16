package com.student.student_api.Repository;

// Use the Entity, not the DTO
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<com.student.student_api.entity.Student, Long> {
}