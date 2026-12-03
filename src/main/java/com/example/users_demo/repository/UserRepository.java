package com.example.users_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.users_demo.entity.User;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, String> {

    //ログイン
    User findByUserid(String userid);

    //メールアドレス
    User findByEmail(String email);

    //User update
    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.userid = :userid, u.username = :username, u.email = :email, u.role= :role WHERE u.id = :id")
    void updateByAdminUser(
        @Param("id") String id,
        @Param("userid") String userid,
        @Param("username") String username,
        @Param("email") String email,
        @Param("role") String role
    );

    //User update
    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.userid = :userid, u.username = :username, u.email = :email WHERE u.id = :id")
    void updateUser(
        @Param("id") String id,
        @Param("userid") String userid,
        @Param("username") String username,
        @Param("email") String email
    );

    //Password update
    @Modifying
    @Transactional
    @Query("UPDATE User u SET u.userpw = :userpw WHERE u.id = :id")
    void updatePw(
        @Param("id") String id,
        @Param("userpw") String userpw
    );
}
