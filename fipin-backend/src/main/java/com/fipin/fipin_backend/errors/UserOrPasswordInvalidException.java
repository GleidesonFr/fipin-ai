package com.fipin.fipin_backend.errors;

public class UserOrPasswordInvalidException extends RuntimeException{
    public UserOrPasswordInvalidException(){
        super("User or Password are invalid");
    }
    
}
