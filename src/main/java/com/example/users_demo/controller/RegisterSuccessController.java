package com.example.users_demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegisterSuccessController{

    @GetMapping("/register-success")
    public String registersuccess(){
        return "register-success";
    }
}