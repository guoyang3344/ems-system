package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.FaultRepair;

public interface FaultRepairService extends IService<FaultRepair> {
    Page<FaultRepair> pageWithCondition(Page<FaultRepair> page, String repairCode, String faultDescription,
                                          String faultLevel, String status, Long equipmentId);
}
