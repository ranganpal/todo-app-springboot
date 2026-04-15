package com.ranganpal.todo.repository;

import com.ranganpal.todo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    // Standard CRUD methods are built-in!
}