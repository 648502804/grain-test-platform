package com.xinliang.grain.controller;

import com.xinliang.grain.common.Result;
import com.xinliang.grain.dto.WxLoginDTO;
import com.xinliang.grain.entity.*;
import com.xinliang.grain.service.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/wx")
public class WxController {

    private final WxUserService wxUserService;
    private final DeviceService deviceService;
    private final DeviceRepairService repairService;
    private final PlatformMessageService messageService;
    private final UserFeedbackService feedbackService;
    private final SystemConfigService configService;

    public WxController(WxUserService wxUserService, DeviceService deviceService,
                        DeviceRepairService repairService, PlatformMessageService messageService,
                        UserFeedbackService feedbackService, SystemConfigService configService) {
        this.wxUserService = wxUserService;
        this.deviceService = deviceService;
        this.repairService = repairService;
        this.messageService = messageService;
        this.feedbackService = feedbackService;
        this.configService = configService;
    }

    @PostMapping("/login")
    public Result<Map<String, String>> wxLogin(@RequestBody WxLoginDTO dto) {
        // In production, use dto.code to call WeChat API to get openid
        // For now, simulate with code as openid
        String openid = dto.getCode();
        String token = wxUserService.wxLogin(openid, dto.getNickname(), dto.getAvatar());
        return Result.ok(Map.of("token", token));
    }

    @PostMapping("/bind-phone")
    public Result<Void> bindPhone(@RequestBody WxLoginDTO dto) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        wxUserService.bindPhone(userId, dto.getPhone(), dto.getCountryCode());
        return Result.ok();
    }

    @GetMapping("/profile")
    public Result<WxUser> getProfile() {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return Result.ok(wxUserService.getById(userId));
    }

    @PutMapping("/profile")
    public Result<Void> updateProfile(@RequestBody WxUser user) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        user.setId(userId);
        user.setOpenid(null);
        wxUserService.updateProfile(user);
        return Result.ok();
    }

    @GetMapping("/devices")
    public Result<List<Device>> getDevices() {
        return Result.ok(deviceService.list());
    }

    @PostMapping("/repairs")
    public Result<Void> submitRepair(@RequestBody DeviceRepair repair) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        repair.setWxUserId(userId);
        repairService.submitRepair(repair);
        return Result.ok();
    }

    @GetMapping("/messages")
    public Result<List<PlatformMessage>> getMessages() {
        return Result.ok(messageService.getPublishedMessages());
    }

    @GetMapping("/messages/{id}")
    public Result<PlatformMessage> getMessage(@PathVariable Long id) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        messageService.markAsRead(userId, id);
        return Result.ok(messageService.getById(id));
    }

    @PostMapping("/feedbacks")
    public Result<Void> submitFeedback(@RequestBody UserFeedback feedback) {
        Long userId = (Long) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        feedback.setWxUserId(userId);
        feedbackService.submitFeedback(feedback);
        return Result.ok();
    }

    @GetMapping("/about")
    public Result<Map<String, String>> getAbout() {
        return Result.ok(configService.getAllConfig());
    }
}
