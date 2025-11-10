package com.trafforge.example.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Teacher extends Person {
    int course;
    @ManyToMany(
            cascade = CascadeType.MERGE
    )
    @JoinTable(
            name = "teacher_school",
            joinColumns = @JoinColumn(name = "teacher_id"),
            inverseJoinColumns = @JoinColumn(name = "school_id"))
    @JsonManagedReference
    List<School> schools;
    double salary;

    public Teacher(String firstName, String lastName, String email, Integer age,List<School> schools, int courseID, double salary) {
        super(firstName, lastName, email, age);
        this.schools = schools;
        this.course = courseID;
        this.salary = salary;
    }
    public Teacher(String firstName, String lastName, String email, Integer age) {
        super(firstName, lastName, email, age);
    }
}
