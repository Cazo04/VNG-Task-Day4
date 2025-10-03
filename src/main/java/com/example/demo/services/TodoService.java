package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entities.Todo;
import com.example.demo.interfaces.TodoItf;

@Service
public class TodoService {
    private final TodoItf todo;

    @Autowired
    public TodoService(TodoItf todo) {
        this.todo = todo;
    }

    public List<Todo> findAll() {
        return todo.findAll();
    }

    public Todo findById(Long id) {
        return todo.findById(id);
    }

    public Todo create(String title, boolean completed) {
        return todo.create(title, completed);
    }

    public Todo update(Long id, String title, boolean completed) {
        return todo.update(id, title, completed);
    }

    public void delete(Long id) {
        todo.delete(id);
    }
}
