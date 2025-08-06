package com.virtual.app.HelloWorld;

import com.virtual.app.HelloWorld.service.TodoService;

public class Main {
    public static void main(String[] args) {
        TodoService todoService = new TodoService();
        todoService.todoCall();
    }
}
