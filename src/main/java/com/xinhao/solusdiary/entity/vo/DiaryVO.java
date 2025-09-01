package com.xinhao.solusdiary.entity.vo;

import lombok.Data;
import java.util.Date;

@Data
public class DiaryVO {
    private Long id;
    private Date date;
    private String mood;
    private String content;
    private String mediaUrl;
} 