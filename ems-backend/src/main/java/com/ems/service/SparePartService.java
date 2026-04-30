package com.ems.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ems.entity.SparePart;

public interface SparePartService extends IService<SparePart> {
    Page<SparePart> pageWithCondition(Page<SparePart> page, String partCode, String partName,
                                        String partType, String status);
}
