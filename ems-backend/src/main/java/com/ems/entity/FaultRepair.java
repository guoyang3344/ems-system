package com.ems.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("ems_fault_repair")
public class FaultRepair {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long equipmentId;
    private String repairCode;
    private String faultDescription;
    private String faultLevel;
    private String reporter;
    private LocalDateTime reportTime;
    private String handler;
    private LocalDateTime handleTime;
    private String handleResult;
    private String status;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableLogic
    private Integer deleted;
}
