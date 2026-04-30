package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.Role;

public interface RoleService extends IService<Role> {
    Page<Role> pageWithCondition(Page<Role> page, String roleName, String roleCode, Integer status);
}
