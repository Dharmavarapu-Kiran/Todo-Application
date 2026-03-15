package com.example.todoapplication.Exception;

public class TodoNotFoundException extends RuntimeException{
    public TodoNotFoundException(int id){
        super("Todo was not found");
    }
}
