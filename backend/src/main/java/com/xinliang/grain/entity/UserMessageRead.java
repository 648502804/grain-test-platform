package com.xinliang.grain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_message_read")
public class UserMessageRead {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long wxUserId;
    private Long messageId;
    private LocalDateTime readAt;
}
