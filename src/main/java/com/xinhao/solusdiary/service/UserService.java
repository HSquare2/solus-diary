package com.xinhao.solusdiary.service;

import com.xinhao.solusdiary.entity.User;

public interface UserService {
    User getUserById(Long id);
    User getUserByUsername(String username);
    User getUserByEmail(String email);
    User getUserByPhone(String phone);
    boolean saveUser(User user);
} 