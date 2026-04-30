package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.MaintenancePlan;

public interface MaintenancePlanService extends IService<MaintenancePlan> {
    Page<MaintenancePlan> pageWithCondition(Page<MaintenancePlan> page, String planCode, String planName,
                                               String maintenanceType, String status, Long equipmentId);
}
