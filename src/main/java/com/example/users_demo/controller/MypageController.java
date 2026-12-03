package com.example.users_demo.controller;

import com.example.users_demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class MypageController{

    @GetMapping("/mypage")
    public String mypage(
            HttpServletRequest request,
            Model model
        ){

        HttpSession session = request.getSession(false);

        if(session == null){
        return "redirect:/login";
        }

        User loginUser = (User) session.getAttribute("loginUser");
        model.addAttribute("loginUser", loginUser);

        request.setAttribute("user", loginUser);

        return "mypage";
    }
}