package com.student.student_api.Service;
import com.student.student_api.DTO.StudentDTO;
import com.student.student_api.Repository.StudentRepository;
import com.student.student_api.Service.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentServices {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentDTO> getAllStudents(){
        List<com.student.student_api.entity.Student> students = studentRepository.findAll();
        return students.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private StudentDTO mapToDTO(com.student.student_api.entity.Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        return dto;
    }


    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        com.student.student_api.entity.Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existingStudent.setName(studentDTO.getName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setAge(studentDTO.getAge());
        com.student.student_api.entity.Student updatedStudent = studentRepository.save(existingStudent);
        return mapToDTO(updatedStudent);
    }

    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        com.student.student_api.entity.Student student = new com.student.student_api.entity.Student();
        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setAge(studentDTO.getAge());
        com.student.student_api.entity.Student savedStudent = studentRepository.save(student);
        return mapToDTO(savedStudent);
    }
    }
