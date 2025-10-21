package com.fipin.fipin_backend.controllers;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.fipin.fipin_backend.errors.CourseAlreadyExistsException;
import com.fipin.fipin_backend.errors.CourseNotFoundException;
import com.fipin.fipin_backend.errors.DisciplineAlreadyExistsException;
import com.fipin.fipin_backend.errors.DisciplineNotFoundException;
import com.fipin.fipin_backend.errors.ErrorsResponse;
import com.fipin.fipin_backend.errors.EventNotFoundException;
import com.fipin.fipin_backend.errors.UserAlreadyExistsException;
import com.fipin.fipin_backend.errors.UserNotFoundException;
import com.fipin.fipin_backend.errors.UserOrPasswordInvalidException;
import com.fipin.fipin_backend.errors.GradeNotFoundException;


@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorsResponse> UserNotFound(UserNotFoundException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage(), "api/users");

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorsResponse> UserAlreadyExists(UserAlreadyExistsException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.CONFLICT.value(), "Conflict", ex.getMessage(), "api/users/register");

        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(UserOrPasswordInvalidException.class)
    public ResponseEntity<ErrorsResponse> UserOrPasswordInvalid(UserOrPasswordInvalidException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.UNAUTHORIZED.value(), "Unauthorized", ex.getMessage(), "api/users/login");

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }

    @ExceptionHandler(CourseAlreadyExistsException.class)
    public ResponseEntity<ErrorsResponse> CourseAlreadyExists(CourseAlreadyExistsException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.CONFLICT.value(), "Conflict", ex.getMessage(), "api/courses");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(CourseNotFoundException.class)
    public ResponseEntity<ErrorsResponse> CourseNotFound(CourseNotFoundException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage(), "api/courses");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(DisciplineAlreadyExistsException.class)
    public ResponseEntity<ErrorsResponse> DisciplineAlreadyExists(DisciplineAlreadyExistsException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.CONFLICT.value(), "Conflict", ex.getMessage(), "api/disciplines");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(DisciplineNotFoundException.class)
    public ResponseEntity<ErrorsResponse> DisciplineNotFound(DisciplineNotFoundException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage(), "api/disciplines");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ErrorsResponse> EventNotFound(EventNotFoundException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage(), "api/events");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(GradeNotFoundException.class)
    public ResponseEntity<ErrorsResponse> GradeNotFound(GradeNotFoundException ex){
        ErrorsResponse error = new ErrorsResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage(), "api/grades");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
