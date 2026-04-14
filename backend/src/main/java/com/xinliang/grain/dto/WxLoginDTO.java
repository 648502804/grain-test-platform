package com.xinliang.grain.dto;

import lombok.Data;

@Data
public class WxLoginDTO {
    private String code;
    private String phone;
    private String verifyCode;
    private String countryCode;
    private String nickname;
    private String avatar;
}
