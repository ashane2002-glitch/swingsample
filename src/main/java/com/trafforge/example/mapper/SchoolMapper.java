package com.trafforge.example.mapper;

import com.trafforge.example.dto.SchoolDto;
import com.trafforge.example.entity.School;
import org.springframework.stereotype.Service;

@Service
public class SchoolMapper
{
    public SchoolDto toSchoolDto(School school){
        return new SchoolDto(school.getName());
    }
}
