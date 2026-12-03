package com.example.users_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Controller;


/*
@RestController
public class HelloController{
    @GetMapping("/hello")
    public String hello(){
        return "Hello World";
    }
}
*/

@Controller
public class HelloController{
    @GetMapping("/hello")
    public String hello(){
        return "hello"; //hello.htmlを返す
    }
}