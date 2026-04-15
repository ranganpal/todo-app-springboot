package com.ranganpal.todo.controller;

import com.ranganpal.todo.dto.TodoDTO;
import com.ranganpal.todo.model.Todo;
import com.ranganpal.todo.service.TodoService;

import lombok.RequiredArgsConstructor;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    public List<Todo> getAll() {
        return todoService.getAllTodos();
    }

    @PostMapping
    public Todo create(@RequestBody TodoDTO dto) {
        return todoService.createTodo(dto);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable @NonNull Long id, @RequestBody TodoDTO dto) {
        return todoService.updateTodo(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable @NonNull Long id) {
        todoService.deleteTodo(id);
        return "Todo deleted successfully!";
    }
}