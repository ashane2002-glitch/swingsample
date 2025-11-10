package com.trafforge.example.controller.school;

import com.trafforge.example.Repository.SchoolRepository;
import com.trafforge.example.mapper.SchoolMapper;

public class SchoolServiceImplementation extends SchoolService {

    public SchoolServiceImplementation(SchoolRepository schoolRepository, SchoolMapper schoolMapper) {
        super(schoolRepository, schoolMapper);
    }
}
