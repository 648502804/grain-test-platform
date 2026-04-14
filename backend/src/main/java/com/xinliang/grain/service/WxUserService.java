package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.common.BusinessException;
import com.xinliang.grain.entity.WxUser;
import com.xinliang.grain.mapper.WxUserMapper;
import com.xinliang.grain.security.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class WxUserService extends ServiceImpl<WxUserMapper, WxUser> {

    private final JwtUtil jwtUtil;

    public WxUserService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public WxUser getByOpenid(String openid) {
        return getOne(new LambdaQueryWrapper<WxUser>()
                .eq(WxUser::getOpenid, openid));
    }

    public String wxLogin(String openid, String nickname, String avatar) {
        WxUser user = getByOpenid(openid);
        if (user == null) {
            user = new WxUser();
            user.setOpenid(openid);
            user.setNickname(nickname);
            user.setAvatar(avatar);
            user.setStatus(1);
            save(user);
        }
        return jwtUtil.generateToken(user.getId(), user.getOpenid(), "wx_user");
    }

    public void bindPhone(Long userId, String phone, String countryCode) {
        WxUser user = getById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        user.setPhone(phone);
        user.setCountryCode(countryCode);
        updateById(user);
    }

    public void updateProfile(WxUser user) {
        updateById(user);
    }
}
