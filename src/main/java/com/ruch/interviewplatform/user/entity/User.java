package com.ruch.interviewplatform.user.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Table(name="users")
@Entity
public class User {

    @Column(name="id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(name="email")
    private String email;

    @Column(name="password_hash")
    private String password_hash;
    @Column(name="role")
    private String role;
    @Column(name="created_at")
    private LocalDateTime created_at;
    @Column(name="account_status")
    private String account_status;


}
