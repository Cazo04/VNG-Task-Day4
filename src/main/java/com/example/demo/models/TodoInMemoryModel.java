package com.example.demo.models;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Component;

import com.example.demo.entities.Todo;
import com.example.demo.exceptions.NotFoundException;
import com.example.demo.interfaces.TodoItf;

@Component("inMemoryModel")
public class TodoInMemoryModel implements TodoItf {
    private final ConcurrentHashMap<Long, Todo> todos = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public TodoInMemoryModel() {
        // Initialize with some sample data
        create("Learn Spring Boot", false);
        create("Build REST API", false);
        create("Complete Todo App", false);
    }

    @Override
    public List<Todo> findAll() {
        return new ArrayList<>(todos.values());
    }

    @Override
    public Todo findById(Long id) {
        Todo todo = todos.get(id);
        if (todo == null) {
            throw new NotFoundException("Todo not found with id: " + id);
        }
        return todo;
    }

    @Override
    public Todo create(String title, boolean completed) {
        Long id = nextId.getAndIncrement();
        Todo todo = new Todo(id, title, completed);
        todos.put(id, todo);
        return todo;
    }

    @Override
    public Todo update(Long id, String title, boolean completed) {
        Todo existingTodo = findById(id); // This will throw NotFoundException if not found
        existingTodo.setTitle(title);
        existingTodo.setCompleted(completed);
        todos.put(id, existingTodo);
        return existingTodo;
    }

    @Override
    public void delete(Long id) {
        Todo todo = todos.remove(id);
        if (todo == null) {
            throw new NotFoundException("Todo not found with id: " + id);
        }
    }
}
