package com.ems.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ems.common.PageResult;
import com.ems.common.Result;
import com.ems.entity.FaultRepair;
import com.ems.service.FaultRepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fault-repair")
public class FaultRepairController {

    @Autowired
    private FaultRepairService faultRepairService;

    @GetMapping("/list")
    public Result<List<FaultRepair>> list() {
        return Result.success(faultRepairService.list());
    }

    @GetMapping("/page")
    public Result<PageResult<FaultRepair>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String repairCode,
            @RequestParam(required = false) String faultDescription,
            @RequestParam(required = false) String faultLevel,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long equipmentId) {

        Page<FaultRepair> page = new Page<>(current, size);
        Page<FaultRepair> result = faultRepairService.pageWithCondition(page, repairCode, faultDescription,
                faultLevel, status, equipmentId);

        PageResult<FaultRepair> pageResult = new PageResult<>();
        pageResult.setRecords(result.getRecords());
        pageResult.setTotal(result.getTotal());
        pageResult.setSize(result.getSize());
        pageResult.setCurrent(result.getCurrent());
        pageResult.setPages(result.getPages());

        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<FaultRepair> getById(@PathVariable Long id) {
        return Result.success(faultRepairService.getById(id));
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody FaultRepair faultRepair) {
        return Result.success(faultRepairService.save(faultRepair));
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody FaultRepair faultRepair) {
        return Result.success(faultRepairService.updateById(faultRepair));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(faultRepairService.removeById(id));
    }
}
