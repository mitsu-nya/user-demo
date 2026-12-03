package com.example.users_demo.controller;

import com.example.users_demo.entity.User;
import com.example.users_demo.entity.Bbs;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;
import java.util.ArrayList;

import com.example.users_demo.repository.BbsRepository;
import com.example.users_demo.repository.UserRepository;
import com.example.users_demo.dto.BbsView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

@Controller
public class PasswordController{

    private final UserRepository userRepository;

    public PasswordController(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/password/edit")
    public String edit(
            HttpServletRequest request,
            Model model
        ){

        HttpSession session = request.getSession(false);

        if(session == null){
            return "redirect:/login";
        }
            

        return "password_edit";
    }

    @PostMapping("/password/update")
    public String update(
            @RequestParam String currentpw,
            @RequestParam String newpw,
            @RequestParam String confirmpw,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
        ){

            HttpSession session = request.getSession(false);
            User loginUser = (User) session.getAttribute("loginUser");

            if(session == null){
                return "redirect:/login";
            }

            //入力値確認
            if( currentpw.isBlank()
                 || newpw.isBlank()
                 || confirmpw.isBlank()){

                    redirectAttributes.addFlashAttribute(
                        "error",
                        "全て入力してください"
                    );

                return "redirect:/mypage_edit";

            }

            //パスワード要件確認
            //10文字以上
            if(newpw.length() < 10){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "パスワードは10文字以上で入力してください"
                );
                return "redirect:/register";
            }

            //使用可能な文字
            if(!newpw.matches("[A-Za-z0-9#$%@]+")){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "使用できるのは半角英数字および記号 # $ % @ のみです"
                );
                return "redirect:/register";
            }

            //文字種チェック
            int count = 0;

            if(newpw.matches(".*[a-z].*")) count++;
            if(newpw.matches(".*[A-Z].*")) count++;
            if(newpw.matches(".*[0-9].*")) count++;
            if(newpw.matches(".*[#$%@].*")) count++;

            if( count < 3 ){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "数字・英大文字・英小文字・記号のうち3種類以上を含めてください"
                );
                return "redirect:/register";
            }

            //pwあってる？
            if( !newpw.equals(confirmpw)){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "確認用パスワードが一致しません"
                );
                return "redirect:/password/edit";
            } 

            //セッションのユーザ情報を取得
            String id = loginUser.getId();
            String pw = loginUser.getUserpw();

            //pw確認
            if( !passwordEncoder.matches(currentpw, pw)){
                redirectAttributes.addFlashAttribute(
                    "error",
                    "現在のパスワードが一致しません"
                );
                return "redirect:/password/edit";
            }

            //パスワードをハッシュ化
            String hashPw = passwordEncoder.encode(newpw);

            loginUser.setUserpw(hashPw);

            userRepository.updatePw( id, hashPw);

            redirectAttributes.addFlashAttribute("message", "パスワードを更新しました");

            return "redirect:/mypage";
    }
}