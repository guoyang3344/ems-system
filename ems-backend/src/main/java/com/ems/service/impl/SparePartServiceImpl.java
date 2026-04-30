package com.ems.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ems.entity.SparePart;
import com.ems.mapper.SparePartMapper;
import com.ems.service.SparePartService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class SparePartServiceImpl extends ServiceImpl<SparePartMapper, SparePart> implements SparePartService {

    @Override
    public Page<SparePart> pageWithCondition(Page<SparePart> page, String partCode, String partName,
                                                String partType, String status) {
        LambdaQueryWrapper<SparePart> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(partCode), SparePart::getPartCode, partCode);
        wrapper.like(StringUtils.hasText(partName), SparePart::getPartName, partName);
        wrapper.eq(StringUtils.hasText(partType), SparePart::getPartType, partType);
        wrapper.eq(StringUtils.hasText(status), SparePart::getStatus, status);
        wrapper.orderByDesc(SparePart::getCreateTime);
        return page(page, wrapper);
    }
}
