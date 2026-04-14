package com.xinliang.grain.controller;

import com.xinliang.grain.common.Result;
import com.xinliang.grain.service.SystemConfigService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/settings")
public class SettingsController {

    private final SystemConfigService configService;

    public SettingsController(SystemConfigService configService) {
        this.configService = configService;
    }

    @GetMapping
    public Result<Map<String, String>> getAll() {
        return Result.ok(configService.getAllConfig());
    }

    @PutMapping
    public Result<Void> update(@RequestBody Map<String, String> configs) {
        configs.forEach(configService::updateConfig);
        return Result.ok();
    }
}
