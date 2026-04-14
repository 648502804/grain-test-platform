package com.xinliang.grain.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinliang.grain.entity.Project;
import com.xinliang.grain.mapper.ProjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProjectService extends ServiceImpl<ProjectMapper, Project> {

    public Page<Project> pageList(int pageNum, int pageSize, String keyword) {
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Project::getProjectName, keyword)
                    .or().like(Project::getProjectCode, keyword);
        }
        wrapper.orderByDesc(Project::getCreatedAt);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
