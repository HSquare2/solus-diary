package com.xinhao.solusdiary.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Diary {
    private Long id;
    private Long userId;
    private Date date;
    private String mood;
    private String content;
    private String mediaUrl;
    private Date createdAt;
    private Date updatedAt;
} 