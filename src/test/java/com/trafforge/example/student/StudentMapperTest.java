package com.trafforge.example.student;

import com.trafforge.example.dto.StudentDto;
import com.trafforge.example.dto.StudentResponseDto;
import com.trafforge.example.entity.School;
import com.trafforge.example.entity.Student;
import com.trafforge.example.mapper.StudentMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentMapperTest {
    private StudentMapper mapper;
    @BeforeEach
    void setUp() {
        mapper = new StudentMapper();
    }
    @Test
    public void ShouldMapStudentDtoToStudentClass() {
        StudentDto dto = new StudentDto(
                "John",
                "Doe",
                "john@mail.com",
                1
        );

        Student student = mapper.toStudent(dto);

        Assertions.assertEquals(dto.firstName(),student.getFirstName());
        Assertions.assertEquals(dto.lastName(),student.getLastName());
        Assertions.assertEquals(dto.email(),student.getEmail());
        assertNotNull(student.getSchool());
        Assertions.assertEquals(dto.schoolId(),student.getSchool().getId());
    }

    @Test
    public void should_throw_null_pointer_exception_when_studentDto_is_null(){

        var exp = assertThrows(NullPointerException.class, () -> mapper.toStudent(null));
        assertEquals("The student Dto should not be null.", exp.getMessage());
    }

    @Test
    public void ShouldMapTOStudentResponseDto(){
        Student student  = new Student(
                "Jane",
                "Smith",
                3,
                "last@gmail.com",
                20

        );

        School school = new School();
        school.setId(1);
        school.setName("test school");

        student.setSchool(school);

        StudentResponseDto studentResponseDto = mapper.toStudentReponse(student);

        Assertions.assertEquals(student.getFirstName(), studentResponseDto.firstName());
        Assertions.assertEquals(student.getLastName(), studentResponseDto.lastName());
        Assertions.assertEquals(student.getSchool().getName(), studentResponseDto.schoolName());
    }

}