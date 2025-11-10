package com.trafforge.example.dto;

import java.time.LocalDateTime;

public record ExceptionModelDto(int statusCode,LocalDateTime date, String Messege, Object detail) {
}
