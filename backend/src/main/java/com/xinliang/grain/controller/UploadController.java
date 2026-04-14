package com.xinliang.grain.controller;

import com.xinliang.grain.common.Result;
import com.xinliang.grain.service.FileUploadService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/upload")
public class UploadController {

    private final FileUploadService fileUploadService;

    public UploadController(FileUploadService fileUploadService) {
        this.fileUploadService = fileUploadService;
    }

    @PostMapping
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        return Result.ok(fileUploadService.upload(file));
    }
}
