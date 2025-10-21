package com.fipin.fipin_backend.errors;

public class UserAlreadyExistsException extends RuntimeException{
    
    public UserAlreadyExistsException(){
        super("Error: user already exists.");
    }
}
