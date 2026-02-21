package com.example.demo.entity;

import com.example.demo.enums.Role;
import com.example.demo.utils.DateAudit;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class User extends DateAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
