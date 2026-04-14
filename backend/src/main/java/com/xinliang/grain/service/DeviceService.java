package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.Device;
import com.xinliang.grain.entity.DeviceOperator;
import com.xinliang.grain.mapper.DeviceMapper;
import com.xinliang.grain.mapper.DeviceOperatorMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class DeviceService extends ServiceImpl<DeviceMapper, Device> {

    private final DeviceOperatorMapper deviceOperatorMapper;

    public DeviceService(DeviceOperatorMapper deviceOperatorMapper) {
        this.deviceOperatorMapper = deviceOperatorMapper;
    }

    public Page<Device> pageList(int pageNum, int pageSize, String deviceCode,
                                  String deviceModel, String operatorName, String boundUnit) {
        LambdaQueryWrapper<Device> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(deviceCode)) {
            wrapper.like(Device::getDeviceCode, deviceCode);
        }
        if (StringUtils.hasText(deviceModel)) {
            wrapper.like(Device::getDeviceModel, deviceModel);
        }
        if (StringUtils.hasText(boundUnit)) {
            wrapper.like(Device::getBoundUnit, boundUnit);
        }
        wrapper.orderByDesc(Device::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    @Transactional
    public void bindOperator(Long deviceId, Long operatorId) {
        DeviceOperator rel = new DeviceOperator();
        rel.setDeviceId(deviceId);
        rel.setOperatorId(operatorId);
        deviceOperatorMapper.insert(rel);
    }

    @Transactional
    public void unbindOperator(Long deviceId, Long operatorId) {
        deviceOperatorMapper.delete(new LambdaQueryWrapper<DeviceOperator>()
                .eq(DeviceOperator::getDeviceId, deviceId)
                .eq(DeviceOperator::getOperatorId, operatorId));
    }

    public List<DeviceOperator> getDeviceOperators(Long deviceId) {
        return deviceOperatorMapper.selectList(new LambdaQueryWrapper<DeviceOperator>()
                .eq(DeviceOperator::getDeviceId, deviceId));
    }
}
