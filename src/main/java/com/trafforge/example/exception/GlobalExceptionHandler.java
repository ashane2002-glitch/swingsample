package com.trafforge.example.exception;

import com.trafforge.example.dto.ExceptionModelDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;

import static com.fasterxml.jackson.databind.type.LogicalType.DateTime;

@ControllerAdvice //this annotation is specifically used for global exception handling
public class GlobalExceptionHandler {
    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<Object> handleRuntimeException(RuntimeException exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(exception.getMessage());
    }

    @ExceptionHandler({StudentNotFoundException.class})
    public ResponseEntity<Object> handleStudentNotFoundException(StudentNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ExceptionModelDto(HttpStatus.INTERNAL_SERVER_ERROR.value(),LocalDateTime.now(),exception.getMessage(),null));
    }

    @ExceptionHandler({NoFieldsToUpdateException.class})
    public ResponseEntity<Object> handleStudentNotFoundException(NoFieldsToUpdateException exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ExceptionModelDto(HttpStatus.INTERNAL_SERVER_ERROR.value(),LocalDateTime.now(),exception.getMessage(),null));

    }

    @ExceptionHandler({NoSuchFieldException.class})
    public ResponseEntity<Object> handleStudentNotFoundException(NoSuchFieldException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ExceptionModelDto(HttpStatus.NOT_FOUND.value(),LocalDateTime.now(),exception.getMessage(),null));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exp
    ) {
        var errors = new HashMap<String, String>();
        exp.getBindingResult().getAllErrors()
                .forEach(error -> {
                    var fieldName = ((FieldError) error).getField();
                    var errorMessage = error.getDefaultMessage();
                    errors.put(fieldName, errorMessage);
                });
        return new ResponseEntity<>(new ExceptionModelDto(HttpStatus.METHOD_NOT_ALLOWED.value(),LocalDateTime.now(),"Error with data passed",errors), HttpStatus.BAD_REQUEST);
    }
}
