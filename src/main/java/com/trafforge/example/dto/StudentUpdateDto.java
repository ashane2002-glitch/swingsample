package com.trafforge.example.dto;

public record StudentUpdateDto(
        int studentID,
        String firstName,
        String lastName) {
}
