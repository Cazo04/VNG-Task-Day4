package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.entities.Todo;

public interface TodoItf {
    List<Todo> findAll();
    Todo findById(Long id);
    Todo create(String title, boolean completed);
    Todo update(Long id, String title, boolean completed);
    void delete(Long id);
}
