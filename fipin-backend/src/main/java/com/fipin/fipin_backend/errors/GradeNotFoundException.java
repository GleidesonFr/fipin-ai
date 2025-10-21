package com.fipin.fipin_backend.errors;

public class GradeNotFoundException extends RuntimeException{
    
    public GradeNotFoundException(){
        super("Grade not exists.");
    }
}
