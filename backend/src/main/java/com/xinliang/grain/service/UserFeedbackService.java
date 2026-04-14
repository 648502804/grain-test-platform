package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.UserFeedback;
import com.xinliang.grain.mapper.UserFeedbackMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class UserFeedbackService extends ServiceImpl<UserFeedbackMapper, UserFeedback> {

    public Page<UserFeedback> pageList(int pageNum, int pageSize, String status) {
        LambdaQueryWrapper<UserFeedback> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(status)) {
            wrapper.eq(UserFeedback::getStatus, status);
        }
        wrapper.orderByDesc(UserFeedback::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    public void submitFeedback(UserFeedback feedback) {
        feedback.setStatus("pending");
        save(feedback);
    }
}
