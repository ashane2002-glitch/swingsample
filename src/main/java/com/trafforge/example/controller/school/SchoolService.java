package com.trafforge.example.controller.school;

import com.trafforge.example.Repository.SchoolRepository;
import com.trafforge.example.dto.SchoolDto;
import com.trafforge.example.entity.School;
import com.trafforge.example.mapper.SchoolMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchoolService {
    private final SchoolRepository schoolRepository;
    private final SchoolMapper schoolMapper;

    public SchoolService(SchoolRepository schoolRepository, SchoolMapper schoolMapper) {
        this.schoolRepository = schoolRepository;
        this.schoolMapper = schoolMapper;
    }

    public School create(School school){
        return schoolRepository.save(school);
    }

    public List<SchoolDto> findAll(){
        return schoolRepository.findAll()
                .stream()
                .map(schoolMapper::toSchoolDto)
                .collect(Collectors.toList());
    }
}
