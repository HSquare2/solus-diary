package com.xinhao.solusdiary.service.impl;

import com.xinhao.solusdiary.entity.Diary;
import com.xinhao.solusdiary.entity.dto.DiaryRequest;
import com.xinhao.solusdiary.entity.vo.DiaryVO;

import com.xinhao.solusdiary.mapper.DiaryMapper;

import com.xinhao.solusdiary.service.DiaryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DiaryServiceImpl implements DiaryService {
    @Autowired
    private DiaryMapper diaryMapper;


    @Override
    public boolean uploadDiary(Long userId, DiaryRequest diaryRequest) {
        try {
            Diary diary = new Diary();
            diary.setUserId(userId);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            diary.setDate(sdf.parse(diaryRequest.getDate()));
            diary.setContent(diaryRequest.getContent());
            return diaryMapper.insertDiary(diary) > 0;
        } catch (Exception e) {
            throw new RuntimeException("参数错误: " + e.getMessage(), e);
        }
    }

    @Override
    public List<DiaryVO> getDiariesByMonth(Long userId, int year, int month) {
        List<Diary> diaries = diaryMapper.getDiariesByMonth(userId, year, month);
        return diaries.stream().map(this::toVO).collect(Collectors.toList());
    }

    @Override
    public DiaryVO getDiaryByDate(Long userId, String date) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date parsedDate = sdf.parse(date);
            Diary diary = diaryMapper.getDiaryByDate(userId, parsedDate);
            return diary == null ? null : toVO(diary);
        } catch (Exception e) {
            throw new RuntimeException("日期格式错误: " + e.getMessage(), e);
        }
    }

    @Override
    public List<DiaryVO> searchDiaries(Long userId, String keyword) {
        List<Diary> diaries = diaryMapper.searchDiaries(userId, keyword);
        return diaries.stream().map(this::toVO).collect(Collectors.toList());
    }

    // DO -> VO
    private DiaryVO toVO(Diary diary) {
        DiaryVO vo = new DiaryVO();
        BeanUtils.copyProperties(diary, vo);
        return vo;
    }
} 