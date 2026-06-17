package com.student.student_api.Controller;

import com.student.student_api.DTO.StudentDTO;
import com.student.student_api.Service.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {
    @Autowired
    private StudentServices studentService;

    @GetMapping
    public List<StudentDTO>getStudents(){
        return studentService.getAllStudents();
    }
    @PutMapping("{id}")
    public StudentDTO updateStudent(@PathVariable Long id, @RequestBody StudentDTO studentDTO){
        return studentService.updateStudent(id, studentDTO);
    }
    @PostMapping("/create-student")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentDTO studentDTO) {
        return ResponseEntity.ok(studentService.createStudent(studentDTO));
    }
}
