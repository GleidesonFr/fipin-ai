package com.fipin.fipin_backend.errors;

public class CourseAlreadyExistsException extends RuntimeException{
    
    public CourseAlreadyExistsException(){
        super("Course already exist.");
    }
}
