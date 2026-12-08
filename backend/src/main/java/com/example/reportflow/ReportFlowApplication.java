package com.example.reportflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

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

    /**
     * 数据根目录：数据库、上传文件、结果文件都放这里。
     * SQLite 不会自动创建父目录，必须先建好，否则第一次启动会直接报错。
     */
    private static final String DATA_HOME = System.getProperty("user.home")
            + "/AppData/Roaming/ReportFlow";

    public static void main(String[] args) throws IOException {
        prepareDataDirs();
        SpringApplication.run(ReportFlowApplication.class, args);
    }

    private static void prepareDataDirs() throws IOException {
        Path home = Paths.get(DATA_HOME);
        Files.createDirectories(home.resolve("upload"));
        Files.createDirectories(home.resolve("output"));
    }
}
