package com.example.users_demo.dto;

import com.example.users_demo.entity.Bbs;

public class BbsView {
    private Bbs bbs;
    private String userName;

    public BbsView(Bbs bbs, String userName) {
        this.bbs = bbs;
        this.userName = userName;
    }

    public Bbs getBbs() {
        return bbs;
    }

    public String getUserName() {
        return userName;
    }
}