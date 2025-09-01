package com.xinhao.solusdiary.entity;

import lombok.Data;
import java.util.Date;

@Data
public class UserOauth {
    private Long id;
    private Long userId;
    private String provider;
    private String openid;
    private String unionid;
    private Date createdAt;
} 