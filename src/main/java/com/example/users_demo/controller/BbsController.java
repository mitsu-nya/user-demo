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

@Controller
public class BbsController{

    @Autowired
    private UserRepository userRepository;

    private final BbsRepository bbsRepository;

    public BbsController(BbsRepository bbsRepository){
        this.bbsRepository = bbsRepository;
    }

    @GetMapping("/bbs")
    public String bbs(
            HttpServletRequest request,
            Model model
        ){

        HttpSession session = request.getSession(false);

        if(session == null){
        return "redirect:/login";
        }

        User loginUser = (User) session.getAttribute("loginUser");
        model.addAttribute("loginUser", loginUser);

        List<Bbs> posts     = bbsRepository.findAll();
        List<BbsView> views = new ArrayList<>();

        for(Bbs post : posts){
            User user = userRepository.findById(post.getUserId()).orElse(null);
            String userId = (user != null ) ? user.getUsername() : "退会済みユーザ";

            views.add(new BbsView(post, userId));
        }

        model.addAttribute("posts", views);
        return "bbs";
    }

    //投稿
    @PostMapping("/bbs/post")
    public String post(
            @RequestParam("content") String content,
            HttpServletRequest request
        ){

        //ログインユーザ取得
        User loginUser = (User) request.getSession().getAttribute("loginUser");

        //投稿データ作成
        Bbs bbs = new Bbs();
        bbs.setUserId(loginUser.getId());  //UserのUUID
        bbs.setContent(content);           //フォームの内容

        //保存
        bbsRepository.save(bbs);

        return "redirect:/bbs";
    }

    //編集
    @GetMapping("/bbs/edit")
    public String editformBbs(
            @RequestParam("id") String id,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes,
            Model model
        ){

            HttpSession session = request.getSession(false);

            if(session == null){
                return "redirect:/login";
            }

            User loginUser = (User) session.getAttribute("loginUser");
            model.addAttribute("loginUser", loginUser);

            Bbs bbs = bbsRepository.findById(id).orElse(null);

            //投稿なし
            if( bbs == null ){
                redirectAttributes.addFlashAttribute("error", "投稿が存在しません");
                return "redirect:/bbs";
            }

            if(!bbs.getUserId().equals(loginUser.getId())){
                redirectAttributes.addFlashAttribute("error", "自分以外の投稿は編集禁止です");
                return "redirect:/bbs";
            }

            model.addAttribute("bbs", bbs);
            return "bbs_edit";

    }

    //編集
    @PostMapping("/bbs/edit")
    public String editBbs(
            @RequestParam("id") String id,
            @RequestParam("content") String content,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
        ){

            User loginUser = (User) request.getSession().getAttribute("loginUser");
            if( loginUser == null ){
                return "redirect:/login";
            }

            Bbs bbs = bbsRepository.findById(id).orElse(null);

            if( bbs == null ){
                redirectAttributes.addFlashAttribute("error", "投稿が存在しません");
                return "redirect:/bbs";
            }

            //自分の投稿以外編集禁止
            if(!bbs.getUserId().equals(loginUser.getId())){
                redirectAttributes.addFlashAttribute("error", "自分以外の投稿は編集禁止です");
                return "redirect:/bbs";
            }

            bbsRepository.editBbs(id,content);

            redirectAttributes.addFlashAttribute("message", "編集しました");
        
            return "redirect:/bbs";

    }

    //削除確認
    @GetMapping("/bbs/delete")
    public String deleteConfirm(
            @RequestParam("id") String id,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes,
            Model model
        ){

            User loginUser = (User) request.getSession().getAttribute("loginUser");
            if( loginUser == null ){
                return "redirect:/login";
            }

            Bbs bbs = bbsRepository.findById(id).orElse(null);

            if( bbs == null ){
                redirectAttributes.addFlashAttribute("error", "投稿が存在しません");
                return "redirect:/bbs";
            }

            //自分の投稿以外削除禁止
            if(!bbs.getUserId().equals(loginUser.getId()) && !"admin".equals(loginUser.getRole())){
                return "redirect:/bbs";
            }

            model.addAttribute("bbs", bbs);
            return "bbs_delete_confirm";

    }

    //削除
    @PostMapping("/bbs/delete")
    public String deleteBbs(
            @RequestParam("id") String id,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
        ){

            User loginUser = (User) request.getSession().getAttribute("loginUser");
            if( loginUser == null ){
                return "redirect:/login";
            }

            Bbs bbs = bbsRepository.findById(id).orElse(null);

            if( bbs == null ){
                redirectAttributes.addFlashAttribute("error", "投稿が存在しません");
                return "redirect:/bbs";
            }

            //自分の投稿以外削除禁止
            if(!bbs.getUserId().equals(loginUser.getId()) && !"admin".equals(loginUser.getRole())){
                redirectAttributes.addFlashAttribute("error", "自分以外の投稿は削除禁止です");
                return "redirect:/bbs";
            }

            bbsRepository.deleteBbs(id);

            redirectAttributes.addFlashAttribute("message", "投稿を削除しました");
        
            return "redirect:/bbs";

    }
}