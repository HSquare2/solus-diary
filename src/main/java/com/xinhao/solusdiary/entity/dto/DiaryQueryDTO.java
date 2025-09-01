package com.xinhao.solusdiary.entity.dto;

import lombok.Data;

@Data
public class DiaryQueryDTO {
    private Long userId;
    private Integer year;
    private Integer month;
    private Integer day; // 可选，查具体某一天时用
} 