package com.mydiary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * my-diary 日记应用后端启动类
 *
 * @author my-diary
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class MyDiaryApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyDiaryApplication.class, args);
    }
}
