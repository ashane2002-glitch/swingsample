package com.trafforge.example.controller.student;



import com.trafforge.example.dto.StudentDto;
import com.trafforge.example.dto.StudentResponseDto;
import com.trafforge.example.dto.StudentUpdateDto;

import java.util.List;

public interface StudentService {
    //method signatures
     StudentResponseDto saveStudent(final StudentDto studentDto);
     List<StudentResponseDto> findStudentByName(String name);
     List<StudentResponseDto> findAllStudents();
     void deleteByID(Integer id);
     StudentResponseDto findStudentByID(final Integer id);
    public StudentResponseDto updateStudentNameByID(final StudentUpdateDto student) throws IllegalAccessException;
}
