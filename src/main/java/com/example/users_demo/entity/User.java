package com.example.users_demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;


@Entity
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable=false)
    private String id;

    @Column(nullable=false, unique=true)
    private String userid;

    @Column(nullable=false)
    private String userpw;

    @Column(nullable=false, unique=true)
    private String email;

    @Column(nullable=false)
    private String role;

    @Column(nullable=false)
    private String username;

    @CreationTimestamp
    @Column(nullable=false, updatable=false)
    private LocalDateTime createdAt;

    //-----Getter / Setter ------
    public String getId(){
        return id;
    }

    public String getUserid(){
        return userid;
    }

    public void setUserid(String userid){
        this.userid = userid;
    }

    public String getUserpw(){
        return userpw;
    }

    public void setUserpw(String userpw){
        this.userpw = userpw;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getRole(){
        return role;
    }

    public void setRole(String role){
        this.role = role;
    }

    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}