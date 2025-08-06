package com.virtual.app.HelloWorld.controller;

import com.virtual.app.HelloWorld.service.TodoService1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {

    @GetMapping("/")
    public String todoPrint(){
        return "Hello todo";
    }

    @GetMapping("/{id}")
    public String todoGetId(@PathVariable int id){
        return "Todo With Id: "+id;
    }

    @GetMapping("/id")
    public String todoGetById(@RequestParam("todoId") int id){
        return "Todo With getId: "+id;
    }

    @PostMapping("/create")
    public String todoCreate(@RequestBody String body){
        return "The Record : "+body;
    }

    @DeleteMapping("/remove/{id}")
    public String todoDelete(@PathVariable  int id){
        return "Deleted todo with id : "+ id;
    }

    @Autowired
    private TodoService1 todoService1;

    @GetMapping("/annotation")
    public String todoApi(){
        todoService1.callTodo1();
        return "todo";
    }
}
