package com.xinhao.solusdiary.controller;

import com.xinhao.solusdiary.entity.Diary;
import com.xinhao.solusdiary.entity.dto.DiaryRequest;
import com.xinhao.solusdiary.entity.vo.DiaryVO;
import com.xinhao.solusdiary.response.ApiResponse;
import com.xinhao.solusdiary.service.DiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/diary")
public class DiaryController {
    @Autowired
    private DiaryService diaryService;
//
    @PostMapping("/upload")
    public ApiResponse<Boolean> uploadDiary(@RequestHeader("userId") Long userId, @RequestBody DiaryRequest diaryRequest) {
        try {
            boolean result = diaryService.uploadDiary(userId, diaryRequest);
            if (result) {
                return ApiResponse.success(true);
            } else {
                return ApiResponse.error(500, "保存失败");
            }
        } catch (Exception e) {
            return ApiResponse.error(10002, "请求参数错误: " + e.getMessage());
        }
    }

    @GetMapping("/month")
    public ApiResponse<List<DiaryVO>> getDiariesByMonth(@RequestParam Long userId, @RequestParam int year, @RequestParam int month) {
        List<DiaryVO> diaries = diaryService.getDiariesByMonth(userId, year, month);
        if (diaries == null || diaries.isEmpty()) {
            return ApiResponse.empty();
        }
        return ApiResponse.success(diaries);
    }

    @GetMapping("/date")
    public ApiResponse<DiaryVO> getDiaryByDate(@RequestParam Long userId, @RequestParam String date) {
        try {
            DiaryVO diary = diaryService.getDiaryByDate(userId, date);
            if (diary == null) {
                return ApiResponse.empty();
            }
            return ApiResponse.success(diary);
        } catch (Exception e) {
            return ApiResponse.error(10002, "请求参数错误: " + e.getMessage());
        }
    }

} 