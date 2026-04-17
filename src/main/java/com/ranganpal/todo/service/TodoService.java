package com.ranganpal.todo.service;

import com.ranganpal.todo.dto.TodoDTO;
import com.ranganpal.todo.model.Todo;
import com.ranganpal.todo.repository.TodoRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo createTodo(TodoDTO dto) {
        Todo todo = new Todo();
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        return todoRepository.save(todo);
    }

    public Todo updateTodo(@NonNull Long id, TodoDTO dto) {
        Todo todo = todoRepository.findById(id).orElseThrow(
            () -> new RuntimeException("Todo not found")
        );
        
        todo.setTitle(dto.getTitle());
        todo.setDescription(dto.getDescription());
        todo.setCompleted(dto.isCompleted());
        return todoRepository.save(todo);
    }

    public void deleteTodo(@NonNull Long id) {
        todoRepository.deleteById(id);
    }
}