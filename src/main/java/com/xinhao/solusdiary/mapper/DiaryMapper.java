package com.xinhao.solusdiary.mapper;

import com.xinhao.solusdiary.entity.Diary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Date;
import java.util.List;

@Mapper
public interface DiaryMapper {
    int insertDiary(Diary diary);
    List<Diary> getDiariesByUserId(@Param("userId") Long userId);
    List<Diary> getDiariesByMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);
    Diary getDiaryByDate(@Param("userId") Long userId, @Param("date") Date date);
    List<Diary> searchDiaries(@Param("userId") Long userId, @Param("keyword") String keyword);
} 