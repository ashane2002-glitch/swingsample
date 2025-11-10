package com.trafforge.example.Repository;

import com.trafforge.example.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {

    List<Student> findAllByFirstNameContaining (String firstName);
}
