package com.trafforge.example.mapper;

import com.trafforge.example.dto.TeacherAddDto;
import com.trafforge.example.entity.School;
import com.trafforge.example.entity.Teacher;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TeacherMapper {
    public Teacher ToTeacher(TeacherAddDto teacherDto){
        Teacher teacher = new Teacher(teacherDto.firstName(),teacherDto.lastName(),teacherDto.email(),teacherDto.age(),new ArrayList<>(),teacherDto.courseID(),teacherDto.salary());

        for(int i=0; i < teacherDto.schoolIds().size(); i ++){
            teacher.getSchools().add(new School(teacherDto.schoolIds().get(i)));
        }
        return teacher;
    }
}
