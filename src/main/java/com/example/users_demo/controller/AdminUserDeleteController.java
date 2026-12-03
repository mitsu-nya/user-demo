package com.example.users_demo.controller;

import com.example.users_demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import com.example.users_demo.repository.UserRepository;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminUserDeleteController{

    private final UserRepository userRepository;

    public AdminUserDeleteController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping("/admin/users/delete/{id}")
    public String deleteUser(
            @PathVariable String id,
            Model model,
            RedirectAttributes redirectAttributes,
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

        User user = userRepository.findById(id).orElse(null);

        if( id.equals(loginUser.getId())){
            redirectAttributes.addFlashAttribute("error", "自身は削除できません");
            return "redirect:/admin/users";
        }

        userRepository.deleteById(id);

        redirectAttributes.addFlashAttribute("message", "ユーザを削除しました");
        return "redirect:/admin/users";
    }
}