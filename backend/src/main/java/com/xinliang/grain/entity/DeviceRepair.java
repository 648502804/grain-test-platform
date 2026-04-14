package com.xinliang.grain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("device_repair")
public class DeviceRepair {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long deviceId;
    private String userName;
    private String phone;
    private String province;
    private String city;
    private String district;
    private String address;
    private String problemDesc;
    private String images;
    private String status;
    private Long wxUserId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
