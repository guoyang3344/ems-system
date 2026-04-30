package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.User;

public interface UserService extends IService<User> {
    User getByUsername(String username);
    Page<User> pageWithCondition(Page<User> page, String username, String nickname, String phone, Integer status);
}
