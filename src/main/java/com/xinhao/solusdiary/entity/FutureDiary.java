package com.xinhao.solusdiary.entity;

import lombok.Data;
import java.util.Date;

@Data
public class FutureDiary {
    private Long id;
    private Long userId;
    private String content;
    private Date createdDate;
    private Date deliverDate;
    private Boolean delivered;
    private Date createdAt;
    private Date updatedAt;
} 