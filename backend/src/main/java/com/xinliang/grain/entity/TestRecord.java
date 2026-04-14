package com.xinliang.grain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("test_record")
public class TestRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String recordCode;
    private Long deviceId;
    private Long projectId;
    private Long operatorId;
    private String sampleName;
    private Long foodCategoryId;
    private String testItem;
    private String testResult;
    private BigDecimal testValue;
    private String unit;
    private String standardValue;
    private String conclusion;
    private LocalDateTime testTime;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
