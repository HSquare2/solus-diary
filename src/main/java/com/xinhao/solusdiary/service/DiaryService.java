package com.xinhao.solusdiary.service;

import com.xinhao.solusdiary.entity.Diary;
import com.xinhao.solusdiary.entity.dto.DiaryRequest;
import com.xinhao.solusdiary.entity.vo.DiaryVO;
import java.util.Date;
import java.util.List;

public interface DiaryService {
    boolean uploadDiary(Long userId, DiaryRequest diaryRequest);
    List<DiaryVO> getDiariesByMonth(Long userId, int year, int month);
    DiaryVO getDiaryByDate(Long userId, String date);
    List<DiaryVO> searchDiaries(Long userId, String keyword);
} 