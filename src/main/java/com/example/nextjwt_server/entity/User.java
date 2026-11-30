package com.example.nextjwt_server.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usertbl")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @Column(nullable = false, unique = true, length = 100)
    private  String email;
    @Column(nullable = false)
    private  String password;
    @Column(nullable = false, length = 50)
    private  String name;
    @Column(nullable = false, length = 20)
    private String role;
}
