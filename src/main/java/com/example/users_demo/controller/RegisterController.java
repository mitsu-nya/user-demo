package com.example.users_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.users_demo.entity.User;
import com.example.users_demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegisterController{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @GetMapping("/register")
    public String register(){
        return "register";
    }

    @PostMapping("/register")
    public String registerPost(
        @RequestParam("userid") String userid,
        @RequestParam("username") String username,
        @RequestParam("userpw") String userpw,
        @RequestParam("email") String email,
        RedirectAttributes redirectAttributes,
        Model model
    ){

        //入力値確認
        if( userid.isBlank()
             || username.isBlank()
             || userpw.isBlank()
             || email.isBlank()){

                redirectAttributes.addFlashAttribute(
                    "error",
                    "全て入力してください"
                );

                return "redirect:/register";

        }

        //メールアドレス確認
        if(!email.contains("@")){
            redirectAttributes.addFlashAttribute(
                "error",
                "メールアドレスの形式が不正です"
            );

            return "redirect:/register";
        }
        
        //ユーザ重複？
        User existsUser = userRepository.findByUserid(userid);

        if( existsUser != null && !userid.equals(existsUser.getUserid()) ){
            redirectAttributes.addFlashAttribute(
                "error",
                "ユーザIDが重複しています"
            );

            return "redirect:/register";
        }

        //メールアドレス重複？
        User existsMail = userRepository.findByEmail(email);

        if( existsMail != null && !email.equals(existsMail.getEmail()) ){
            redirectAttributes.addFlashAttribute(
                "error",
                "そのメールアドレスは既に使用されています"
            );

            return "redirect:/register";
        }

        //パスワード要件確認
        //10文字以上
        if(userpw.length() < 10){
            redirectAttributes.addFlashAttribute(
                "error",
                "パスワードは10文字以上で入力してください"
            );
            return "redirect:/register";
        }

        //使用可能な文字
        if(!userpw.matches("[A-Za-z0-9#$%@]+")){
            redirectAttributes.addFlashAttribute(
                "error",
                "使用できるのは半角英数字および記号 # $ % @ のみです"
            );
            return "redirect:/register";
        }

        //文字種チェック
        int count = 0;

        if(userpw.matches(".*[a-z].*")) count++;
        if(userpw.matches(".*[A-Z].*")) count++;
        if(userpw.matches(".*[0-9].*")) count++;
        if(userpw.matches(".*[#$%@].*")) count++;

        if( count < 3 ){
            redirectAttributes.addFlashAttribute(
                "error",
                "数字・英大文字・英小文字・記号のうち3種類以上を含めてください"
            );
            return "redirect:/register";
        }

        //パスワードをハッシュ化
        String hashPw = passwordEncoder.encode(userpw);

        //Userエンティティにセット
        User user = new User();
        user.setUserid(userid);
        user.setUsername(username);
        user.setUserpw(hashPw);
        user.setEmail(email);
        user.setRole("user");

        //UUIDは自動生成
        userRepository.save(user);

        return "redirect:/register-success";
    }
    
}