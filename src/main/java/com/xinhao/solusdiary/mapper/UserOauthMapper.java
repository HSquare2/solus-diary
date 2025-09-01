package com.xinhao.solusdiary.mapper;

import com.xinhao.solusdiary.entity.UserOauth;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserOauthMapper {
    int insertUserOauth(UserOauth userOauth);
    UserOauth getUserOauthByProviderAndOpenid(@Param("provider") String provider, @Param("openid") String openid);
    List<UserOauth> getUserOauthsByUserId(@Param("userId") Long userId);
} 