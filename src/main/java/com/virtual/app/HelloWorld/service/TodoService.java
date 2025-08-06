package com.virtual.app.HelloWorld.service;

import com.virtual.app.HelloWorld.repository.TodoRepo;

public class TodoService {
    private TodoRepo todoRepo;

    public TodoService(){
        todoRepo = new TodoRepo();
    }

    public void todoCall(){
        System.out.println(todoRepo.todoPrint());
    }
}
