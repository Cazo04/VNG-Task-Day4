package com.example.demo.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.example.demo.entities.Todo;
import com.example.demo.exceptions.NotFoundException;
import com.example.demo.interfaces.TodoItf;
import com.example.demo.repositories.TodoRepository;

import jakarta.annotation.PostConstruct;

@Component("databaseModel")
@Primary
public class TodoDatabaseModel implements TodoItf {
    private final TodoRepository todoRepository;
    
    @Autowired
    public TodoDatabaseModel(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    
    @PostConstruct
    public void initData() {
        // Initialize with some sample data if the database is empty
        if (todoRepository.count() == 0) {
            todoRepository.save(new Todo("Learn Spring Boot", false));
            todoRepository.save(new Todo("Build REST API", false));
            todoRepository.save(new Todo("Complete Todo App", false));
            todoRepository.save(new Todo("Set up H2 Database", true));
        }
    }

    @Override
    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    @Override
    public Todo findById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Todo not found with id: " + id));
    }

    @Override
    public Todo create(String title, boolean completed) {
        Todo todo = new Todo(title, completed);
        return todoRepository.save(todo);
    }

    @Override
    public Todo update(Long id, String title, boolean completed) {
        Todo existingTodo = findById(id); // This will throw NotFoundException if not found
        existingTodo.setTitle(title);
        existingTodo.setCompleted(completed);
        return todoRepository.save(existingTodo);
    }

    @Override
    public void delete(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new NotFoundException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }
}
