package com.ems.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("ems_spare_part")
public class SparePart {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String partCode;
    private String partName;
    private String partType;
    private String model;
    private String specification;
    private String unit;
    private Integer stockQuantity;
    private Integer minStock;
    private Integer maxStock;
    private BigDecimal unitPrice;
    private String supplier;
    private String location;
    private String status;
    private String description;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableLogic
    private Integer deleted;
}
