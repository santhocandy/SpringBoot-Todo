package com.virtual.app.HelloWorld.service;

import com.virtual.app.HelloWorld.models.Todo;
import com.virtual.app.HelloWorld.repository.TodoInMemoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoInMemoryService {

    @Autowired
    private TodoInMemoryRepo todoInMemoryRepo;

    public Todo Createtodo(Todo todo){
        return todoInMemoryRepo.save(todo);
    }

    public Todo getTodoById(Long id){
        return todoInMemoryRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Todo Not Found")
        );
    }

    public List<Todo> getAllTodos() {
        return todoInMemoryRepo.findAll();
    }

    public Todo UpdateTodos(Todo updateBody) {
        return todoInMemoryRepo.save(updateBody);
    }

    public void deleteTodo(Long id){
        todoInMemoryRepo.deleteById(id);
    }
}
