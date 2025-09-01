package com.xinhao.solusdiary.service.impl;

import com.xinhao.solusdiary.entity.FutureDiary;
import com.xinhao.solusdiary.mapper.FutureDiaryMapper;
import com.xinhao.solusdiary.service.FutureDiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class FutureDiaryServiceImpl implements FutureDiaryService {
    @Autowired
    private FutureDiaryMapper futureDiaryMapper;

    @Override
    public boolean createFutureDiary(FutureDiary futureDiary) {
        return futureDiaryMapper.insertFutureDiary(futureDiary) > 0;
    }

    @Override
    public List<FutureDiary> getFutureDiariesByMonth(Long userId, int year, int month) {
        return futureDiaryMapper.getFutureDiariesByMonth(userId, year, month);
    }

    @Override
    public FutureDiary getFutureDiaryByDate(Long userId, Date date) {
        return futureDiaryMapper.getFutureDiaryByDate(userId, date);
    }

    @Override
    public void checkAndPushDueDiaries() {
        // 这里可以通过定时任务调用，查找今天未推送的未来日记
        Date today = new Date();
        List<FutureDiary> dueList = futureDiaryMapper.findUndeliveredByDate(today);
        for (FutureDiary diary : dueList) {
            // TODO: 推送逻辑（如 WebSocket、邮件、App 推送等）
            // 推送成功后，标记为已推送
            futureDiaryMapper.markAsDelivered(diary.getId());
        }
    }
} 