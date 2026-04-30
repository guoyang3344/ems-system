package com.ems.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("ems_depreciation_stat")
public class DepreciationStat {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long equipmentId;
    private String equipmentName;
    private String equipmentCode;
    private String statYear;
    private String statMonth;
    private BigDecimal originalValue;
    private BigDecimal accumulatedDepreciation;
    private BigDecimal currentValue;
    private BigDecimal monthlyDepreciation;
    private BigDecimal yearlyDepreciation;
    private LocalDateTime statTime;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableLogic
    private Integer deleted;
}
