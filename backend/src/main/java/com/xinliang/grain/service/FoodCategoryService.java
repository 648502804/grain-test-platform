package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.FoodCategory;
import com.xinliang.grain.mapper.FoodCategoryMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodCategoryService extends ServiceImpl<FoodCategoryMapper, FoodCategory> {

    public List<FoodCategory> getTree() {
        return list(new LambdaQueryWrapper<FoodCategory>()
                .orderByAsc(FoodCategory::getSortOrder));
    }
}
