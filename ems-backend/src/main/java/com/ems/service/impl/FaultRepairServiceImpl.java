package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ems.entity.FaultRepair;
import com.ems.mapper.FaultRepairMapper;
import com.ems.service.FaultRepairService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class FaultRepairServiceImpl extends ServiceImpl<FaultRepairMapper, FaultRepair> implements FaultRepairService {

    @Override
    public Page<FaultRepair> pageWithCondition(Page<FaultRepair> page, String repairCode, String faultDescription,
                                                  String faultLevel, String status, Long equipmentId) {
        LambdaQueryWrapper<FaultRepair> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(repairCode), FaultRepair::getRepairCode, repairCode);
        wrapper.like(StringUtils.hasText(faultDescription), FaultRepair::getFaultDescription, faultDescription);
        wrapper.eq(StringUtils.hasText(faultLevel), FaultRepair::getFaultLevel, faultLevel);
        wrapper.eq(StringUtils.hasText(status), FaultRepair::getStatus, status);
        wrapper.eq(equipmentId != null, FaultRepair::getEquipmentId, equipmentId);
        wrapper.orderByDesc(FaultRepair::getCreateTime);
        return page(page, wrapper);
    }
}
