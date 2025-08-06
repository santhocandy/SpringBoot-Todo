package com.virtual.app.HelloWorld.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @GetMapping
    public String message(){
       return "The Local Home Page";
    }

    @GetMapping("/hello")
    public String sayHelloWorld(){
        return "Hello World!";
    }

    @GetMapping("/name")
    public String sayMyName(){
        return "My Name is Santhosh kumar";
    }
}
