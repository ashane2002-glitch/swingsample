package com.trafforge.example.controller.student;

import com.trafforge.example.dto.StudentDto;
import com.trafforge.example.dto.StudentResponseDto;
import com.trafforge.example.dto.StudentUpdateDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponseDto saveStudent(@Valid @RequestBody StudentDto student){
        return studentService.saveStudent(student);
    }

    @GetMapping("/students")
    public List<StudentResponseDto> findAllStudents(){
        return studentService.findAllStudents();
    }

    @GetMapping("/students/{student-name}")
    public List<StudentResponseDto> findStudentByName(@PathVariable("student-name") String name){
        return studentService.findStudentByName(name);
    }

    @GetMapping("students/{student-id}")
    StudentResponseDto findStudentByID(@PathVariable("student-id") Integer id){
        return studentService.findStudentByID(id);
    }

    @PatchMapping("/students")
    StudentResponseDto updateStudentByID(@Valid @RequestBody StudentUpdateDto student) throws IllegalAccessException {
        return studentService.updateStudentNameByID(student);
    }

    @DeleteMapping("/students")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@RequestParam("studentid") Integer id){
        studentService.deleteByID(id);
    }
}

