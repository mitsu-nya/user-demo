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
public class AdminUserEditController{

    private final UserRepository userRepository;

    public AdminUserEditController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping("/admin/users/edit/{id}")
    public String editUser(
            @PathVariable String id,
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

        User user = userRepository.findById(id).orElse(null);
        model.addAttribute("user", user);

        return "admin/users-edit";
    }

    @PostMapping("/admin/users/update")
    public String updateByAdminUser(
        @RequestParam String id,
        @RequestParam String userid,
        @RequestParam String username,
        @RequestParam String email,
        @RequestParam String role,
        RedirectAttributes redirectAttributes,
        HttpServletRequest request,
        Model model
    ){

        HttpSession session = request.getSession(false);

        if(session == null){
        return "redirect:/login";
        }

        User loginUser = (User) session.getAttribute("loginUser");

        if( !"admin".equals(loginUser.getRole())){
            return "redirect:/error";
        }

        if( id.isBlank()
             || userid.isBlank()
             || username.isBlank()
             || email.isBlank()){

                redirectAttributes.addFlashAttribute(
                    "error",
                    "全て入力してください"
                );

                return "redirect:/admin/users/edit/" + id;

        }

        //メールアドレス確認
        if(!email.contains("@")){
            redirectAttributes.addFlashAttribute(
                "error",
                "メールアドレスの形式が不正です"
            );

            return "redirect:/admin/users/edit/" + id;
        }
        
        //ユーザ重複？
        User existsUser = userRepository.findByUserid(userid);

        if( existsUser != null && !existsUser.getId().equals(id) ){
            redirectAttributes.addFlashAttribute(
                "error",
                "ユーザIDが重複しています"
            );

            return "redirect:/admin/users/edit/" + id;
        }

        //メールアドレス重複？
        User existsMail = userRepository.findByEmail(email);

        if( existsMail != null && !existsMail.getId().equals(id) ){
            redirectAttributes.addFlashAttribute(
                "error",
                "そのメールアドレスは既に使用されています"
            );

            return "redirect:/admin/users/edit/" + id;
        }

        userRepository.updateByAdminUser(
                id,
                userid,
                username,
                email,
                role
        );

        redirectAttributes.addFlashAttribute("message", "ユーザ情報を更新しました");
        
        return "redirect:/admin/users";

    }
}