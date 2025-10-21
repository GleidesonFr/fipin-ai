package com.fipin.fipin_backend.errors;

public class DisciplineNotFoundException extends RuntimeException{
    
    public DisciplineNotFoundException(){
        super("Discipline not found");
    }
}
