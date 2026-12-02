package com.ruch.interviewplatform.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Table(name="users")
@Entity
@NoArgsConstructor
@Getter
@Setter
public class User {

    @PrePersist
    protected void onCreate(){
        if(createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    @Column(name="id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(name="email")
    private String email;
    @Column(name="password_hash")
    private String passwordHash;
    @Column(name="role")
    @Enumerated(EnumType.STRING)
    private UserRole role;
    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Column(name="account_status")
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;


}
