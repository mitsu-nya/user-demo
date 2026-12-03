package com.example.users_demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import com.example.users_demo.entity.User;

@Controller
public class HomeController{

    @GetMapping("/home")
    public String home(
            Model model,
            HttpServletRequest request
        ){

        HttpSession session = request.getSession(false);

        if(session == null){
        return "redirect:/login";
        }

        User loginUser = (User) session.getAttribute("loginUser");
        model.addAttribute("loginUser", loginUser);

        return "home";
    }
}