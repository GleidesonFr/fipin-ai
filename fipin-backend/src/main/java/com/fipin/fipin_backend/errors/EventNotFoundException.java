package com.fipin.fipin_backend.errors;

public class EventNotFoundException extends RuntimeException{
    public EventNotFoundException(){
        super("Event not found.");
    }
}
