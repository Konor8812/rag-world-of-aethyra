package com.illia.aethyra;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AethyraCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(AethyraCoreApplication.class, args);
    }
}

