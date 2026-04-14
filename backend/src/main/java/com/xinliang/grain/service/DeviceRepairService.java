package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.DeviceRepair;
import com.xinliang.grain.mapper.DeviceRepairMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class DeviceRepairService extends ServiceImpl<DeviceRepairMapper, DeviceRepair> {

    public Page<DeviceRepair> pageList(int pageNum, int pageSize, String status, String keyword) {
        LambdaQueryWrapper<DeviceRepair> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(status)) {
            wrapper.eq(DeviceRepair::getStatus, status);
        }
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(DeviceRepair::getUserName, keyword)
                    .or().like(DeviceRepair::getProblemDesc, keyword));
        }
        wrapper.orderByDesc(DeviceRepair::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    public void submitRepair(DeviceRepair repair) {
        repair.setStatus("pending");
        save(repair);
    }
}
