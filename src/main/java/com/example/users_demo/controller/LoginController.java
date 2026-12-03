package com.example.users_demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.users_demo.entity.User;
import com.example.users_demo.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class LoginController{

    @Autowired
    private PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(
        @RequestParam String userid,
        @RequestParam String userpw,
        Model model,
        HttpSession session
    ){

        //DBから検索
        User user = userRepository.findByUserid(userid);

        if( user != null && passwordEncoder.matches(userpw, user.getUserpw())){
            session.setAttribute("loginUser", user);
            return "redirect:/home";
        }

        model.addAttribute("error", "ユーザIDもしくはパスワードが違います。");
        return "login";
    }
}