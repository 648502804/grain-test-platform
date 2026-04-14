package com.xinliang.grain;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xinliang.grain.mapper")
public class GrainTestApplication {
    public static void main(String[] args) {
        SpringApplication.run(GrainTestApplication.class, args);
    }
}
