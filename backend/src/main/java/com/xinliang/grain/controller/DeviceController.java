package com.xinliang.grain.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinliang.grain.common.Result;
import com.xinliang.grain.entity.Device;
import com.xinliang.grain.entity.DeviceOperator;
import com.xinliang.grain.service.DeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public Result<Page<Device>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String deviceCode,
            @RequestParam(required = false) String deviceModel,
            @RequestParam(required = false) String operatorName,
            @RequestParam(required = false) String boundUnit) {
        return Result.ok(deviceService.pageList(pageNum, pageSize, deviceCode, deviceModel, operatorName, boundUnit));
    }

    @GetMapping("/{id}")
    public Result<Device> getById(@PathVariable Long id) {
        return Result.ok(deviceService.getById(id));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Device device) {
        deviceService.save(device);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Device device) {
        device.setId(id);
        deviceService.updateById(device);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        deviceService.removeById(id);
        return Result.ok();
    }

    @PostMapping("/{id}/bind")
    public Result<Void> bindOperator(@PathVariable Long id, @RequestBody Map<String, Long> body) {
        deviceService.bindOperator(id, body.get("operatorId"));
        return Result.ok();
    }

    @PostMapping("/{id}/unbind")
    public Result<Void> unbindOperator(@PathVariable Long id, @RequestBody Map<String, Long> body) {
        deviceService.unbindOperator(id, body.get("operatorId"));
        return Result.ok();
    }

    @GetMapping("/{id}/operators")
    public Result<List<DeviceOperator>> getOperators(@PathVariable Long id) {
        return Result.ok(deviceService.getDeviceOperators(id));
    }
}
