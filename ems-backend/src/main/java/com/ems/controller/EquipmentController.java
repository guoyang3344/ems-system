package com.ems.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ems.common.PageResult;
import com.ems.common.Result;
import com.ems.entity.Equipment;
import com.ems.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @GetMapping("/list")
    public Result<List<Equipment>> list() {
        return Result.success(equipmentService.list());
    }

    @GetMapping("/page")
    public Result<PageResult<Equipment>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String equipmentCode,
            @RequestParam(required = false) String equipmentName,
            @RequestParam(required = false) String equipmentType,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String responsiblePerson) {

        Page<Equipment> page = new Page<>(current, size);
        Page<Equipment> result = equipmentService.pageWithCondition(page, equipmentCode, equipmentName,
                equipmentType, status, responsiblePerson);

        PageResult<Equipment> pageResult = new PageResult<>();
        pageResult.setRecords(result.getRecords());
        pageResult.setTotal(result.getTotal());
        pageResult.setSize(result.getSize());
        pageResult.setCurrent(result.getCurrent());
        pageResult.setPages(result.getPages());

        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<Equipment> getById(@PathVariable Long id) {
        return Result.success(equipmentService.getById(id));
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody Equipment equipment) {
        return Result.success(equipmentService.save(equipment));
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody Equipment equipment) {
        return Result.success(equipmentService.updateById(equipment));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(equipmentService.removeById(id));
    }
}
