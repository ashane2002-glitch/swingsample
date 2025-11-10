package com.trafforge.example.controller.teacher;

import com.trafforge.example.dto.TeacherAddDto;
import com.trafforge.example.entity.Teacher;

public interface TeacherService {
    Teacher AddTeacher(TeacherAddDto teacherDto);

    Teacher getTeacherByID(Integer teacherID);
}
