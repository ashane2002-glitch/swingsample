package com.trafforge.example.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import com.trafforge.example.controller.studentprofile.StudentProfile;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "T_STUDENT")
@Getter
@Setter
public class Student extends Person {
    @ManyToOne
    @JoinColumn(
            name = "school_id"
    )
    @JsonBackReference
    private School school;

    @OneToOne(
            mappedBy = "student",
            cascade = CascadeType.ALL
    )
    private StudentProfile studentProfile;
    private double StudentFee;

//    public School getSchool() {
//        return school;
//    }
//
//    public void setSchool(School school) {
//        this.school = school;
//    }
//
//    public StudentProfile getStudentProfile() {
//        return studentProfile;
//    }
//
//    public void setStudentProfile(StudentProfile studentProfile) {
//        this.studentProfile = studentProfile;
//    }
//
//    public Student() {
//
//    }
//

    public Student(String firstName, String lastName, Integer id, String email, Integer age) {
        super(id,firstName,lastName,email,age);
    }
    public Student(String firstName, String lastName, Integer id, String email, Integer age,School school) {
        super(id,firstName,lastName,email,age);
        this.school = school;
    }

    public Student() {

    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getFirstName() {
//        return firstName;
//    }
//
//
//    public void setFirstName(String firstName) {
//        this.firstName = firstName;
//    }
//
//    public String getLastName() {
//        return lastName;
//    }
//
//    public void setLastName(String lastName) {
//        this.lastName = lastName;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public Integer getAge() {
//        return age;
//    }
//
//    public void setAge(Integer age) {
//        this.age = age;
//    }
}
