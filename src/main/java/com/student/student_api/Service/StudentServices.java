package com.student.student_api.Service;

import com.student.student_api.DTO.StudentDTO;
import java.util.List;

public interface StudentServices {

    // Retrieves all students and returns them as a list of DTOs
    List<StudentDTO> getAllStudents();

    // Saves a new student and returns the created DTO
     StudentDTO createStudent(StudentDTO studentDTO);


    // Updates an existing student by ID and returns the updated DTO
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);

}
