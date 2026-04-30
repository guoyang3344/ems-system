package com.ems.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ems.common.PageResult;
import com.ems.common.Result;
import com.ems.entity.DepreciationStat;
import com.ems.service.DepreciationStatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/depreciation-stat")
public class DepreciationStatController {

    @Autowired
    private DepreciationStatService depreciationStatService;

    @GetMapping("/list")
    public Result<List<DepreciationStat>> list() {
        return Result.success(depreciationStatService.list());
    }

    @GetMapping("/page")
    public Result<PageResult<DepreciationStat>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String equipmentCode,
            @RequestParam(required = false) String equipmentName,
            @RequestParam(required = false) String statYear,
            @RequestParam(required = false) String statMonth) {

        Page<DepreciationStat> page = new Page<>(current, size);
        Page<DepreciationStat> result = depreciationStatService.pageWithCondition(page, equipmentCode,
                equipmentName, statYear, statMonth);

        PageResult<DepreciationStat> pageResult = new PageResult<>();
        pageResult.setRecords(result.getRecords());
        pageResult.setTotal(result.getTotal());
        pageResult.setSize(result.getSize());
        pageResult.setCurrent(result.getCurrent());
        pageResult.setPages(result.getPages());

        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<DepreciationStat> getById(@PathVariable Long id) {
        return Result.success(depreciationStatService.getById(id));
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody DepreciationStat depreciationStat) {
        return Result.success(depreciationStatService.save(depreciationStat));
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody DepreciationStat depreciationStat) {
        return Result.success(depreciationStatService.updateById(depreciationStat));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(depreciationStatService.removeById(id));
    }
}
