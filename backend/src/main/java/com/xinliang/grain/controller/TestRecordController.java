package com.xinliang.grain.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xinliang.grain.common.Result;
import com.xinliang.grain.entity.TestRecord;
import com.xinliang.grain.service.TestRecordService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test-records")
public class TestRecordController {

    private final TestRecordService testRecordService;

    public TestRecordController(TestRecordService testRecordService) {
        this.testRecordService = testRecordService;
    }

    @GetMapping
    public Result<Page<TestRecord>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long deviceId,
            @RequestParam(required = false) Long projectId) {
        return Result.ok(testRecordService.pageList(pageNum, pageSize, keyword, deviceId, projectId));
    }

    @GetMapping("/{id}")
    public Result<TestRecord> getById(@PathVariable Long id) {
        return Result.ok(testRecordService.getById(id));
    }

    @PostMapping
    public Result<Void> add(@RequestBody TestRecord record) {
        testRecordService.save(record);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody TestRecord record) {
        record.setId(id);
        testRecordService.updateById(record);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        testRecordService.removeById(id);
        return Result.ok();
    }
}
