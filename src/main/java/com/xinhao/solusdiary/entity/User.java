package com.xinhao.solusdiary.entity;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private Long id;
    private String username;
    private String email;
    private String phone;
    private String password;
    private Boolean isActive;
    private String role;
    private Date lastLogin;
    private Date createdAt;
    private Date updatedAt;
} 