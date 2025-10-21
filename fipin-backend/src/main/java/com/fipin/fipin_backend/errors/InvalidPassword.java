package com.fipin.fipin_backend.errors;

public class InvalidPassword extends RuntimeException{
    
    public InvalidPassword(){
        super("Invalid Password.");
    }
}
