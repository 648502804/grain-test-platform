package com.xinliang.grain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xinliang.grain.entity.Article;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}
