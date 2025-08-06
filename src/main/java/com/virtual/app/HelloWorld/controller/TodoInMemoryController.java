package com.virtual.app.HelloWorld.controller;

import com.virtual.app.HelloWorld.models.Todo;
import com.virtual.app.HelloWorld.service.TodoInMemoryService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/h2/memory")
public class TodoInMemoryController {

    @Autowired
    private TodoInMemoryService todoInMemoryService;

//    @PostMapping("/createTodo")
//    public Todo createTodo(@RequestBody Todo todoBody){
//        return todoInMemoryService.Createtodo(todoBody);
//    }
//
//    @GetMapping("/{id}")
//    public Todo getTodoById(@PathVariable Long id){
//        return todoInMemoryService.getTodoById(id);
//    }
//
//    @GetMapping("/todo's")
//    public List<Todo> getAllTodo(){
//        return todoInMemoryService.getAllTodos();
//    }
//
//    @PutMapping("/updateTodo")
//    public Todo updateTodo(@RequestBody Todo updateBody){
//        return todoInMemoryService.UpdateTodos(updateBody);
//    }
//
//    @DeleteMapping("/deleteTodo/{id}")
//    public void deleteTodo(@PathVariable Long id){
//        todoInMemoryService.deleteTodo(id);
//    }

    //Here We Can Use the ResponseEntity<>()
    //This ResponseEntity<>() is much better and clear readable


    @PostMapping("/createTodo")
    ResponseEntity<Todo> createTodo1(@RequestBody Todo todoBody){
        return new ResponseEntity<>(todoInMemoryService.Createtodo(todoBody) , HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById1(@PathVariable Long id){
        return new ResponseEntity<>(todoInMemoryService.getTodoById(id),HttpStatus.OK);
    }

    @GetMapping("/todo's")
    ResponseEntity<List<Todo>> getAllTodo1(){
        return new ResponseEntity<List<Todo>>(todoInMemoryService.getAllTodos(),HttpStatus.OK);
    }

    @PutMapping("/updateTodo")
    ResponseEntity<Todo> updateTodo1(@RequestBody Todo updateBody){
        return new ResponseEntity<>(todoInMemoryService.UpdateTodos(updateBody),HttpStatus.OK);
    }

    @DeleteMapping("/deleteTodo/{id}")
    ResponseEntity<String> deleteTodo1(@PathVariable Long id){
        todoInMemoryService.deleteTodo(id);
        return new ResponseEntity<>( "Record Deleted SuccessFully",HttpStatus.OK);
    }

}
