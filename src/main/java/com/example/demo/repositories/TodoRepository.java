package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Todo;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    // JpaRepository provides basic CRUD operations
    // We can add custom query methods here if needed
}