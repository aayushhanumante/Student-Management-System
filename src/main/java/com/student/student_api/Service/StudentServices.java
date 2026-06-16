package com.student.student_api.Service;

import com.student.student_api.DTO.StudentDTO;
import java.util.List;

public interface StudentServices {
    List<StudentDTO> getAllStudents();
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);
    static StudentDTO createStudent(StudentDTO studentDTO);
}