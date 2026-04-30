package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ems.entity.MaintenancePlan;
import com.ems.mapper.MaintenancePlanMapper;
import com.ems.service.MaintenancePlanService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class MaintenancePlanServiceImpl extends ServiceImpl<MaintenancePlanMapper, MaintenancePlan> implements MaintenancePlanService {

    @Override
    public Page<MaintenancePlan> pageWithCondition(Page<MaintenancePlan> page, String planCode, String planName,
                                                      String maintenanceType, String status, Long equipmentId) {
        LambdaQueryWrapper<MaintenancePlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(planCode), MaintenancePlan::getPlanCode, planCode);
        wrapper.like(StringUtils.hasText(planName), MaintenancePlan::getPlanName, planName);
        wrapper.eq(StringUtils.hasText(maintenanceType), MaintenancePlan::getMaintenanceType, maintenanceType);
        wrapper.eq(StringUtils.hasText(status), MaintenancePlan::getStatus, status);
        wrapper.eq(equipmentId != null, MaintenancePlan::getEquipmentId, equipmentId);
        wrapper.orderByDesc(MaintenancePlan::getCreateTime);
        return page(page, wrapper);
    }
}
