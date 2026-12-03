package com.example.users_demo.controller;

import com.example.users_demo.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginSuccessController{

    @GetMapping("/login-success")
    public String loginsuccess(HttpSession session){
        User loginUser = (User) session.getAttribute("loginUser");

        return "login-success";
    }
}