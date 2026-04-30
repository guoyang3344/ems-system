package com.ems.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ems.common.PageResult;
import com.ems.common.Result;
import com.ems.entity.SparePart;
import com.ems.service.SparePartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/spare-part")
public class SparePartController {

    @Autowired
    private SparePartService sparePartService;

    @GetMapping("/list")
    public Result<List<SparePart>> list() {
        return Result.success(sparePartService.list());
    }

    @GetMapping("/page")
    public Result<PageResult<SparePart>> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String partCode,
            @RequestParam(required = false) String partName,
            @RequestParam(required = false) String partType,
            @RequestParam(required = false) String status) {

        Page<SparePart> page = new Page<>(current, size);
        Page<SparePart> result = sparePartService.pageWithCondition(page, partCode, partName, partType, status);

        PageResult<SparePart> pageResult = new PageResult<>();
        pageResult.setRecords(result.getRecords());
        pageResult.setTotal(result.getTotal());
        pageResult.setSize(result.getSize());
        pageResult.setCurrent(result.getCurrent());
        pageResult.setPages(result.getPages());

        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<SparePart> getById(@PathVariable Long id) {
        return Result.success(sparePartService.getById(id));
    }

    @PostMapping
    public Result<Boolean> save(@RequestBody SparePart sparePart) {
        return Result.success(sparePartService.save(sparePart));
    }

    @PutMapping
    public Result<Boolean> update(@RequestBody SparePart sparePart) {
        return Result.success(sparePartService.updateById(sparePart));
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(sparePartService.removeById(id));
    }
}
