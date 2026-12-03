package com.example.users_demo.controller;

import com.example.users_demo.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import com.example.users_demo.repository.UserRepository;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MypageEditController{

    private final UserRepository userRepository;

    public MypageEditController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping("/mypage/edit")
    public String edit(
            Model model,
            HttpServletRequest request
        ){

            HttpSession session = request.getSession(false);

            if(session == null){
                return "redirect:/login";
            }

            User loginUser = (User) session.getAttribute("loginUser");

            model.addAttribute("loginUser", loginUser);
            model.addAttribute("user", loginUser);

            //request.setAttribute("user", loginUser);

            return "mypage_edit";
    }

    @PostMapping("/mypage/update")
    public String update(
            @RequestParam String userid,
            @RequestParam String username,
            @RequestParam String email,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
        ){

            HttpSession session = request.getSession(false);
            User loginUser = (User) session.getAttribute("loginUser");

            if(session == null){
                return "redirect:/login";
            }

            //入力値確認
            if( userid.isBlank()
                 || username.isBlank()
                 || email.isBlank()){

                    redirectAttributes.addFlashAttribute(
                        "error",
                        "全て入力してください"
                    );

                return "redirect:/mypage_edit";

            }

            //メールアドレス確認
            if(!email.contains("@")){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "メールアドレスの形式が不正です"
                );

                return "redirect:/mypage/edit";
            }
        
            //ユーザ重複？
            User existsUser = userRepository.findByUserid(userid);

            if( existsUser != null && !existsUser.getId().equals(loginUser.getId()) ){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "ユーザIDが重複しています"
                );

                return "redirect:/mypage/edit";
            }

            //メールアドレス重複？
            User existsMail = userRepository.findByEmail(email);

            if( existsMail != null && !existsMail.getEmail().equals(loginUser.getEmail()) ){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "そのメールアドレスは既に使用されています"
                );

                return "redirect:/mypage_edit";
            }

            //セッションのユーザ情報を更新
            String id = loginUser.getId();
            loginUser.setUserid(userid);
            loginUser.setUsername(username);
            loginUser.setEmail(email);

            userRepository.updateUser(
                id,
                userid,
                username,
                email
            );

            redirectAttributes.addFlashAttribute("message", "ユーザ情報を更新しました");

            return "redirect:/mypage";
    }
}