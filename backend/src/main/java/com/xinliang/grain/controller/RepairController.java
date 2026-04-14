package com.xinliang.grain.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinliang.grain.common.Result;
import com.xinliang.grain.entity.DeviceRepair;
import com.xinliang.grain.service.DeviceRepairService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/repairs")
public class RepairController {

    private final DeviceRepairService repairService;

    public RepairController(DeviceRepairService repairService) {
        this.repairService = repairService;
    }

    @GetMapping
    public Result<Page<DeviceRepair>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String keyword) {
        return Result.ok(repairService.pageList(pageNum, pageSize, status, keyword));
    }

    @GetMapping("/{id}")
    public Result<DeviceRepair> getById(@PathVariable Long id) {
        return Result.ok(repairService.getById(id));
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody DeviceRepair repair) {
        repair.setId(id);
        repairService.updateById(repair);
        return Result.ok();
    }
}
