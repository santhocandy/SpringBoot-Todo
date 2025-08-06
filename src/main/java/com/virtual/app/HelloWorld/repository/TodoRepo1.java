package com.virtual.app.HelloWorld.repository;

import org.springframework.stereotype.Component;

@Component
public class TodoRepo1 {
    public String fetchTodo(){
        return "Fetching todo list 1 list 2 list 3";
    }
}
