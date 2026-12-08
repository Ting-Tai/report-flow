package com.example.reportflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * ReportFlow 启动类。
 *
 * <p>注意：等 Mapper 接口写出来后，再在这里加
 * {@code @MapperScan("com.example.reportflow.mapper")}，
 * 现在包还不存在，提前加只会让启动日志多一条 warn。
 */
@SpringBootApplication
@EnableAsync
public class ReportFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReportFlowApplication.class, args);
    }
}
