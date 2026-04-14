package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.TestRecord;
import com.xinliang.grain.mapper.TestRecordMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class TestRecordService extends ServiceImpl<TestRecordMapper, TestRecord> {

    public Page<TestRecord> pageList(int pageNum, int pageSize, String keyword,
                                      Long deviceId, Long projectId) {
        LambdaQueryWrapper<TestRecord> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(TestRecord::getRecordCode, keyword)
                    .or().like(TestRecord::getSampleName, keyword);
        }
        if (deviceId != null) {
            wrapper.eq(TestRecord::getDeviceId, deviceId);
        }
        if (projectId != null) {
            wrapper.eq(TestRecord::getProjectId, projectId);
        }
        wrapper.orderByDesc(TestRecord::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
