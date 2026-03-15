package com.example.todoapplication.Exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(int id){
        super("Could not found exception");
    }
}
