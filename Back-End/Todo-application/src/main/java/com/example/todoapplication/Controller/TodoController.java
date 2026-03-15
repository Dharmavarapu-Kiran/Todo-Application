package com.example.todoapplication.Controller;

import com.example.todoapplication.Exception.TodoNotFoundException;
import com.example.todoapplication.Exception.UserNotFoundException;
import com.example.todoapplication.Model.Todo;
import com.example.todoapplication.Model.User;
import com.example.todoapplication.Repository.TodoRepository;
import com.example.todoapplication.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;
    @Autowired
    private UserRepository userRepository;


    @PostMapping("/users/{userId}/todos")
    Todo newTodo(@RequestBody Todo newTodo, @PathVariable int userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        newTodo.setUser(user);
        return todoRepository.save(newTodo);
    }


    @GetMapping("/users/{userId}/todos")
    List<Todo> getUserTodos(@PathVariable int userId){
        return todoRepository.findByUserId(userId);
    }


    @GetMapping("/todo/{id}")
    Todo getTodoById(@PathVariable int id){
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }


    @PutMapping("/todos/{id}")
    public Todo updateTodo(@RequestBody Todo newTodo, @PathVariable int id) {

        return todoRepository.findById(id)
                .map(todo -> {
                    todo.setTask(newTodo.getTask());
                    todo.setDescription(newTodo.getDescription());
                    todo.setCompleted(newTodo.isCompleted());
                    return todoRepository.save(todo);
                }).orElseThrow(() -> new TodoNotFoundException(id));
    }

    @DeleteMapping("/todos/{id}")
    String DeleteTodo(@PathVariable int id){
        if(!todoRepository.existsById(id)){
            throw new TodoNotFoundException(id);
        }
        todoRepository.deleteById(id);
        return "User with Id" + id + "has been Successfully Removed";
    }

}