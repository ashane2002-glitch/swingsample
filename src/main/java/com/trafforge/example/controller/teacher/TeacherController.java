package com.trafforge.example.controller.teacher;

import com.trafforge.example.dto.TeacherAddDto;
import com.trafforge.example.entity.Teacher;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Stack;

@RestController
public class TeacherController {
    public TeacherService teacherService;

    TeacherController(TeacherService teacherService){
        this.teacherService =  teacherService;
    }

    @PostMapping("/teachers")
    public Teacher AddTeacher(@Valid @RequestBody TeacherAddDto teacher){
        return teacherService.AddTeacher(teacher);
    }

    @GetMapping("teacher/{teacher-id}")
    public Teacher GetTeacher(@PathVariable("teacher-id") Integer teacherID){
        return teacherService.getTeacherByID(teacherID);
    }
}
