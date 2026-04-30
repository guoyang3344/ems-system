package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ems.entity.Equipment;
import com.ems.mapper.EquipmentMapper;
import com.ems.service.EquipmentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class EquipmentServiceImpl extends ServiceImpl<EquipmentMapper, Equipment> implements EquipmentService {

    @Override
    public Page<Equipment> pageWithCondition(Page<Equipment> page, String equipmentCode, String equipmentName,
                                               String equipmentType, String status, String responsiblePerson) {
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(equipmentCode), Equipment::getEquipmentCode, equipmentCode);
        wrapper.like(StringUtils.hasText(equipmentName), Equipment::getEquipmentName, equipmentName);
        wrapper.eq(StringUtils.hasText(equipmentType), Equipment::getEquipmentType, equipmentType);
        wrapper.eq(StringUtils.hasText(status), Equipment::getStatus, status);
        wrapper.like(StringUtils.hasText(responsiblePerson), Equipment::getResponsiblePerson, responsiblePerson);
        wrapper.orderByDesc(Equipment::getCreateTime);
        return page(page, wrapper);
    }
}
