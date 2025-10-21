package com.fipin.fipin_backend.errors;

public class DisciplineAlreadyExistsException extends RuntimeException{
    
    public DisciplineAlreadyExistsException(){
        super("Discipline already exist.");
    }
}
