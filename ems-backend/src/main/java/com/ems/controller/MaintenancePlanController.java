package com.ems.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ems.common.PageResult;
import com.ems.common.Result;
import com.ems.entity.MaintenancePlan;
import com.ems.service.MaintenancePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance-plan")
public class MaintenancePlanController {

    @Autowired
    private MaintenancePlanService maintenancePlanService;

    @GetMapping("/list")
    public Result<List<MaintenancePlan>> list() {
        return Result.success(maintenancePlanService.list());
    }

    @GetMapping("/page")
    public Result<PageResult<MaintenancePlan>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String planCode,
            @RequestParam(required = false) String planName,
            @RequestParam(required = false) String maintenanceType,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long equipmentId) {

        Page<MaintenancePlan> page = new Page<>(current, size);
        Page<MaintenancePlan> result = maintenancePlanService.pageWithCondition(page, planCode, planName,
                maintenanceType, status, equipmentId);

        PageResult<MaintenancePlan> pageResult = new PageResult<>();
        pageResult.setRecords(result.getRecords());
        pageResult.setTotal(result.getTotal());
        pageResult.setSize(result.getSize());
        pageResult.setCurrent(result.getCurrent());
        pageResult.setPages(result.getPages());

        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<MaintenancePlan> getById(@PathVariable Long id) {
        return Result.success(maintenancePlanService.getById(id));
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody MaintenancePlan maintenancePlan) {
        return Result.success(maintenancePlanService.save(maintenancePlan));
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody MaintenancePlan maintenancePlan) {
        return Result.success(maintenancePlanService.updateById(maintenancePlan));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(maintenancePlanService.removeById(id));
    }
}
