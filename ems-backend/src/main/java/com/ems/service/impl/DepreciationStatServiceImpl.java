package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ems.entity.DepreciationStat;
import com.ems.mapper.DepreciationStatMapper;
import com.ems.service.DepreciationStatService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class DepreciationStatServiceImpl extends ServiceImpl<DepreciationStatMapper, DepreciationStat> implements DepreciationStatService {

    @Override
    public Page<DepreciationStat> pageWithCondition(Page<DepreciationStat> page, String equipmentCode,
                                                       String equipmentName, String statYear, String statMonth) {
        LambdaQueryWrapper<DepreciationStat> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(equipmentCode), DepreciationStat::getEquipmentCode, equipmentCode);
        wrapper.like(StringUtils.hasText(equipmentName), DepreciationStat::getEquipmentName, equipmentName);
        wrapper.eq(StringUtils.hasText(statYear), DepreciationStat::getStatYear, statYear);
        wrapper.eq(StringUtils.hasText(statMonth), DepreciationStat::getStatMonth, statMonth);
        wrapper.orderByDesc(DepreciationStat::getStatTime);
        return page(page, wrapper);
    }
}
