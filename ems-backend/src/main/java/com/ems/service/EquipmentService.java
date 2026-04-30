package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.Equipment;

public interface EquipmentService extends IService<Equipment> {
    Page<Equipment> pageWithCondition(Page<Equipment> page, String equipmentCode, String equipmentName, 
                                        String equipmentType, String status, String responsiblePerson);
}
