package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.PlatformMessage;
import com.xinliang.grain.entity.UserMessageRead;
import com.xinliang.grain.mapper.PlatformMessageMapper;
import com.xinliang.grain.mapper.UserMessageReadMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PlatformMessageService extends ServiceImpl<PlatformMessageMapper, PlatformMessage> {

    private final UserMessageReadMapper userMessageReadMapper;

    public PlatformMessageService(UserMessageReadMapper userMessageReadMapper) {
        this.userMessageReadMapper = userMessageReadMapper;
    }

    public Page<PlatformMessage> pageList(int pageNum, int pageSize, String keyword) {
        LambdaQueryWrapper<PlatformMessage> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(PlatformMessage::getTitle, keyword);
        }
        wrapper.orderByDesc(PlatformMessage::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    public List<PlatformMessage> getPublishedMessages() {
        return list(new LambdaQueryWrapper<PlatformMessage>()
                .eq(PlatformMessage::getStatus, "published")
                .orderByDesc(PlatformMessage::getPublishedAt));
    }

    public void markAsRead(Long wxUserId, Long messageId) {
        UserMessageRead existing = userMessageReadMapper.selectOne(
                new LambdaQueryWrapper<UserMessageRead>()
                        .eq(UserMessageRead::getWxUserId, wxUserId)
                        .eq(UserMessageRead::getMessageId, messageId));
        if (existing == null) {
            UserMessageRead read = new UserMessageRead();
            read.setWxUserId(wxUserId);
            read.setMessageId(messageId);
            userMessageReadMapper.insert(read);
        }
    }
}
