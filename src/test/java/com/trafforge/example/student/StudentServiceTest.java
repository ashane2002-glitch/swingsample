package com.trafforge.example.student;

import com.trafforge.example.Repository.StudentRepository;
import com.trafforge.example.controller.student.StudentService;
import com.trafforge.example.dto.StudentDto;
import com.trafforge.example.dto.StudentResponseDto;
import com.trafforge.example.entity.School;
import com.trafforge.example.entity.Student;
import com.trafforge.example.mapper.StudentMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    //which service we want to test
    @InjectMocks  //mocikcing framwork will try to find the anything with mock annotation that a re compatible with Studentservice
    private StudentService studentService;

    //declare the dependencies
    @Mock
    private StudentRepository repository;
    @Mock
    private StudentMapper studentMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

    }

    @Test
    public void should_successfully_save_a_student(){
        //Given
        StudentDto dto = new StudentDto(
                "John",
                "Doe",
                "john@gmail.com",
                1
        );

        Student student = new Student(
                "John",
                "Doe",
                1,
                "john@gmail.com",
                null
        );

        Student savedStudent = new Student(
                "John",
                "Doe",
                1,
                "john@gmail.com",
                null
        );



        //Mock the calls
        //mocking the first mapper
        Mockito.when(studentMapper.toStudent(dto))
                .thenReturn(student);
        //Mock the repository
        //when repository.save(student) is called this will return savedStudent object
        Mockito.when(repository.save(student))
                .thenReturn(savedStudent);
        Mockito.when(studentMapper.toStudentReponse(savedStudent))
                .thenReturn(new StudentResponseDto(
                        "John",
                        "Doe",
                        null
                        ));

        //when
        StudentResponseDto responseDto = studentService.saveStudent(dto);

        //Then
        assertEquals(dto.firstName(), responseDto.firstName());
        assertEquals(dto.lastName(), responseDto.lastName());

        //below is to check whether these methods are called only once
        Mockito.verify(studentMapper,Mockito.times(1)).toStudent(dto);
        Mockito.verify(repository, Mockito.times(1)).save(student);
        Mockito.verify(studentMapper,Mockito.times(1)).toStudentReponse(savedStudent);
    }

    @Test
    public void shouldReturnAllTheStudent(){
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(
                "John",
                "Doe",
                1,
                "john@gmail.com",
                null));

        Mockito.when(repository.findAll()).thenReturn(studentList);
        Mockito.when(studentMapper.toStudentReponse(Mockito.any(Student.class)))
                .thenReturn(new StudentResponseDto(
                        "John",
                        "Doe",
                        null
                        ));
    }

    @Test
    public void ShouldReturnAllStudentByNameContains(){
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(
                "John",
                "Doe",
                1,
                "john@gmail.com",
                null,
                new School(
                        "test"
                )));

        StudentResponseDto studentResponseDto = new StudentResponseDto(
                "John",
                "Doe",
                "test"
        );

        Mockito.when(repository.findAllByFirstNameContaining("Joh")).thenReturn(studentList);
        Mockito.when(studentMapper.toStudentReponse(Mockito.any(Student.class)))
                .thenReturn(new StudentResponseDto(
                        "John",
                        "Doe",
                        "test"
                ));
        assertEquals(studentList.get(0).getSchool().getName(), studentResponseDto.schoolName());
    }
}