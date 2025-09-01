package com.xinhao.solusdiary.mapper;

import com.xinhao.solusdiary.entity.FutureDiary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Date;
import java.util.List;

@Mapper
public interface FutureDiaryMapper {
    int insertFutureDiary(FutureDiary futureDiary);
    List<FutureDiary> getFutureDiariesByUserId(@Param("userId") Long userId);
    List<FutureDiary> getFutureDiariesByMonth(@Param("userId") Long userId, @Param("year") int year, @Param("month") int month);
    FutureDiary getFutureDiaryByDate(@Param("userId") Long userId, @Param("date") Date date);
    List<FutureDiary> findUndeliveredByDate(@Param("date") Date date);
    int markAsDelivered(@Param("id") Long id);
} 