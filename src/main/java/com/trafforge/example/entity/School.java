package com.trafforge.example.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class School {

    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    @OneToMany(
            mappedBy = "school"
    )

    @JsonBackReference
    private List<Student> students;

    @ManyToMany(
            mappedBy = "schools"
    )
    @JsonBackReference
    private List<Teacher> teachers;

    public School(){
    }

    public School(Integer id) {
        this.id = id;
    }

    public School(String name) {
        this.name = name;
    }
}
