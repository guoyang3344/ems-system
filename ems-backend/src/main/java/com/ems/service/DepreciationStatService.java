package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.DepreciationStat;

public interface DepreciationStatService extends IService<DepreciationStat> {
    Page<DepreciationStat> pageWithCondition(Page<DepreciationStat> page, String equipmentCode, 
                                                String equipmentName, String statYear, String statMonth);
}
