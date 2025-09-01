package com.xinhao.solusdiary.entity.dto;

import lombok.Data;
 
@Data
public class DiaryRequest {
    private String date;    // 建议用 String，便于前端传参
    private String content;
} 