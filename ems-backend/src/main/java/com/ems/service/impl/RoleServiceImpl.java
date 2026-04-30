package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ems.entity.Role;
import com.ems.mapper.RoleMapper;
import com.ems.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Override
    public Page<Role> pageWithCondition(Page<Role> page, String roleName, String roleCode, Integer status) {
        LambdaQueryWrapper<Role> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(roleName), Role::getRoleName, roleName);
        wrapper.like(StringUtils.hasText(roleCode), Role::getRoleCode, roleCode);
        wrapper.eq(status != null, Role::getStatus, status);
        wrapper.orderByDesc(Role::getCreateTime);
        return page(page, wrapper);
    }
}
