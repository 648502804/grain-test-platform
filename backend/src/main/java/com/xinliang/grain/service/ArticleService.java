package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.Article;
import com.xinliang.grain.mapper.ArticleMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ArticleService extends ServiceImpl<ArticleMapper, Article> {

    public Page<Article> pageList(int pageNum, int pageSize, String keyword, String status) {
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Article::getTitle, keyword);
        }
        if (StringUtils.hasText(status)) {
            wrapper.eq(Article::getStatus, status);
        }
        wrapper.orderByDesc(Article::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
