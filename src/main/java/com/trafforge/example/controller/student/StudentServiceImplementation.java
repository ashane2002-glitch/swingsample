package com.trafforge.example.controller.student;

import com.trafforge.example.Repository.StudentRepository;
import com.trafforge.example.dto.StudentDto;
import com.trafforge.example.dto.StudentResponseDto;
import com.trafforge.example.dto.StudentUpdateDto;
import com.trafforge.example.exception.StudentNotFoundException;
import com.trafforge.example.mapper.StudentMapper;
import com.trafforge.example.utils.Utils;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImplementation implements StudentService{
    private final StudentRepository repository;
    private final StudentMapper studentMapper;
    private final Utils utils;

    public StudentServiceImplementation(StudentRepository repository, StudentMapper studentMapper,Utils utils) {
        this.repository = repository;
        this.studentMapper = studentMapper;
        this.utils = utils;
    }

    public StudentResponseDto saveStudent(final StudentDto studentDto){
        var student = studentMapper.toStudent(studentDto);
        var savedStudent = repository.save(student);
        return studentMapper.toStudentReponse(savedStudent);
    }


    public StudentResponseDto findStudentByID(final Integer id){
        var savedStudent = repository
                .findById(id)
                .orElseThrow(()-> new StudentNotFoundException("Student Not found"));
        return studentMapper.toStudentReponse(savedStudent);
    }

    public StudentResponseDto updateStudentNameByID(final StudentUpdateDto student) throws IllegalAccessException {
        var savedStudent = repository
                .findById(student.studentID())
                .orElseThrow(()-> new StudentNotFoundException("Student Not found"));

        List<String> fields = new ArrayList<>();
        fields.add("firstName");
        fields.add("lastName");

        utils.checkIfParametersAreDif(savedStudent,student,fields);
        savedStudent.setFirstName(student.firstName());
        savedStudent.setLastName(student.lastName());

        return studentMapper.toStudentReponse(repository.save(savedStudent));
    }

    public List<StudentResponseDto> findAllStudents(){
        return repository.findAll()
                .stream()
                .map(studentMapper::toStudentReponse)
                .collect(Collectors.toList());
    }


    public List<StudentResponseDto> findStudentByName(String name){
        return repository.findAllByFirstNameContaining(name)
                .stream()
                .map(studentMapper::toStudentReponse)
                .collect(Collectors.toList());
    }


    public void deleteByID(Integer id){
        repository.deleteById(id);
    }
}
