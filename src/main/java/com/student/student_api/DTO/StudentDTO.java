package com.student.student_api.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Data
public class StudentDTO {
    public StudentDTO() {
    }

    private Long Id;
    private String Name;
    private String email;
    private int age;

}

