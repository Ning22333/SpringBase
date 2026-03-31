package com.ning.controller.impl;

import com.ning.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ning.utils.AliyunOSSOperation;

import java.io.File;
import java.util.Objects;

@Slf4j
@RestController
public class UploadController {
    @Autowired
    private AliyunOSSOperation aliyunOSSOperation;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传：{}", file.getName());
        String url=aliyunOSSOperation.upload(file);
        log.info("文件上传OSS,url：{}", url);
        return Result.success(url);
    }
}
