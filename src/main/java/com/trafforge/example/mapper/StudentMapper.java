package com.trafforge.example.mapper;

import com.trafforge.example.dto.StudentDto;
import com.trafforge.example.dto.StudentResponseDto;
import com.trafforge.example.entity.School;
import com.trafforge.example.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {


    public Student toStudent(StudentDto studentDto) {
        if(studentDto == null){
            throw new NullPointerException("The student Dto should not be null.");
        }
        Student student = new Student();
        student.setFirstName(studentDto.firstName());
        student.setLastName(studentDto.lastName());
        student.setEmail(studentDto.email());

        School school = new School();
        school.setId(studentDto.schoolId());
        student.setSchool(school);
        return student;
    }

    public StudentResponseDto toStudentReponse(Student student) {
        StudentResponseDto studentResponseDto = new StudentResponseDto(student.getFirstName(),
                student.getLastName(),
                student.getSchool().getName());
        return studentResponseDto;
    }
}
