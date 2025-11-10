package com.trafforge.example.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record TeacherAddDto(@NotEmpty(message = "Firstname should not be empty")
                            String firstName,
                            @NotEmpty(message = "Lastname should not be empty")
                            String lastName,
                            String email,
                            int age,
                            List<Integer> schoolIds,
                            double salary,
                            int courseID
                            ) {
}
