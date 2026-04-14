package com.xinliang.grain.controller;

import com.xinliang.grain.common.Result;
import com.xinliang.grain.entity.FoodCategory;
import com.xinliang.grain.service.FoodCategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food-categories")
public class FoodCategoryController {

    private final FoodCategoryService foodCategoryService;

    public FoodCategoryController(FoodCategoryService foodCategoryService) {
        this.foodCategoryService = foodCategoryService;
    }

    @GetMapping
    public Result<List<FoodCategory>> list() {
        return Result.ok(foodCategoryService.getTree());
    }

    @PostMapping
    public Result<Void> add(@RequestBody FoodCategory category) {
        foodCategoryService.save(category);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody FoodCategory category) {
        category.setId(id);
        foodCategoryService.updateById(category);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        foodCategoryService.removeById(id);
        return Result.ok();
    }
}
