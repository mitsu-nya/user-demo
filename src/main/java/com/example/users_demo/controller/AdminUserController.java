package com.example.users_demo.controller;

import com.example.users_demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import com.example.users_demo.repository.UserRepository;

@Controller
public class AdminUserController{

    private final UserRepository userRepository;

    public AdminUserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping("/admin/users")
    public String users(
            Model model,
            HttpServletRequest request
        ){

        HttpSession session = request.getSession(false);

        if(session == null){
        return "redirect:/login";
        }

        User loginUser = (User) session.getAttribute("loginUser");
        model.addAttribute("loginUser", loginUser);

        if( !"admin".equals(loginUser.getRole())){
            return "redirect:/error";
        }

        model.addAttribute("users", userRepository.findAll());
        return "admin/users";
    }
}