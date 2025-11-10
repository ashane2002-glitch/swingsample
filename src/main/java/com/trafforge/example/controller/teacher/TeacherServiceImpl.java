package com.trafforge.example.controller.teacher;

import com.trafforge.example.Repository.TeacherRepository;
import com.trafforge.example.dto.TeacherAddDto;
import com.trafforge.example.entity.School;
import com.trafforge.example.entity.Teacher;
import com.trafforge.example.exception.StudentNotFoundException;
import com.trafforge.example.mapper.TeacherMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {
    private TeacherRepository teacherRepository;
    private TeacherMapper teacherMapper;

    TeacherServiceImpl(TeacherRepository teacherRepository, TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper =  teacherMapper;
    }


    public Teacher AddTeacher(TeacherAddDto teacherDto) {
        Teacher teacher = teacherMapper.ToTeacher(teacherDto);
        return teacherRepository.save(teacher);
    }

    @Override
    public Teacher getTeacherByID(Integer teacherID) {
        return teacherRepository.findById(teacherID).orElseThrow(()-> new StudentNotFoundException("Teacher Not found"));
    }

}
