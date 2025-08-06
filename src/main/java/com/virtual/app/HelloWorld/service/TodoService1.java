package com.virtual.app.HelloWorld.service;

import com.virtual.app.HelloWorld.repository.TodoRepo1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService1 {

    @Autowired
    private TodoRepo1 todoRepo1;

    public void callTodo1(){
        System.out.println(todoRepo1.fetchTodo());
    }
}
