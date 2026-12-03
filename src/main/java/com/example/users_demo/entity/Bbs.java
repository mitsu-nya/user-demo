package com.example.users_demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "bbs")
public class Bbs{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable=false)
    private String id;

    @Column(nullable=false)
    private String userId;

    @Column(nullable=false)
    private String content;

    @CreationTimestamp
    @Column(nullable=false, updatable=false)
    private LocalDateTime createdAt;

    //-----Getter / Setter ------
    public String getId(){
        return id;
    }

    public String getUserId(){
        return userId;
    }

    public void setUserId(String userId){
        this.userId = userId;
    }

    public String getContent(){
        return content;
    }

    public void setContent(String content){
        this.content = content;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
}