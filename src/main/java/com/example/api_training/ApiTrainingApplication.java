package com.example.api_training;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ApiTrainingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiTrainingApplication.class, args);
    }
}