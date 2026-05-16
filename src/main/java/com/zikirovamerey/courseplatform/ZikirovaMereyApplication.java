package com.zikirovamerey.courseplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ZikirovaMereyApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZikirovaMereyApplication.class, args);
    }
}
