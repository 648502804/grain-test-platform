package com.xinliang.grain.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinliang.grain.common.Result;
import com.xinliang.grain.entity.UserFeedback;
import com.xinliang.grain.service.UserFeedbackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedbacks")
public class FeedbackController {

    private final UserFeedbackService feedbackService;

    public FeedbackController(UserFeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping
    public Result<Page<UserFeedback>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String status) {
        return Result.ok(feedbackService.pageList(pageNum, pageSize, status));
    }

    @GetMapping("/{id}")
    public Result<UserFeedback> getById(@PathVariable Long id) {
        return Result.ok(feedbackService.getById(id));
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody UserFeedback feedback) {
        feedback.setId(id);
        feedbackService.updateById(feedback);
        return Result.ok();
    }
}
