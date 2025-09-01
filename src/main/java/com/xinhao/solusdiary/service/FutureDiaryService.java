package com.xinhao.solusdiary.service;

import com.xinhao.solusdiary.entity.FutureDiary;
import java.util.Date;
import java.util.List;

public interface FutureDiaryService {
    boolean createFutureDiary(FutureDiary futureDiary);
    List<FutureDiary> getFutureDiariesByMonth(Long userId, int year, int month);
    FutureDiary getFutureDiaryByDate(Long userId, Date date);
    void checkAndPushDueDiaries();
} 