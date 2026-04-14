package com.xinliang.grain.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinliang.grain.common.Result;
import com.xinliang.grain.entity.PlatformMessage;
import com.xinliang.grain.service.PlatformMessageService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final PlatformMessageService messageService;

    public MessageController(PlatformMessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping
    public Result<Page<PlatformMessage>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword) {
        return Result.ok(messageService.pageList(pageNum, pageSize, keyword));
    }

    @GetMapping("/{id}")
    public Result<PlatformMessage> getById(@PathVariable Long id) {
        return Result.ok(messageService.getById(id));
    }

    @PostMapping
    public Result<Void> add(@RequestBody PlatformMessage message) {
        if ("published".equals(message.getStatus())) {
            message.setPublishedAt(LocalDateTime.now());
        }
        messageService.save(message);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody PlatformMessage message) {
        message.setId(id);
        messageService.updateById(message);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        messageService.removeById(id);
        return Result.ok();
    }
}
