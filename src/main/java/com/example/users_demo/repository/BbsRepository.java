package com.example.users_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Query;
import com.example.users_demo.entity.Bbs;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;

public interface BbsRepository extends JpaRepository<Bbs, String>{

    //bbs edit
    @Modifying
    @Transactional
    @Query("UPDATE Bbs b SET b.content = :content where id = :id")
    void editBbs(
        @Param("id") String id,
        @Param("content") String content
    );

    //bbs delet
    @Modifying
    @Transactional
    @Query("DELETE FROM Bbs b where b.id = :id")
    void deleteBbs(
        @Param("id") String id
    );
}