package com.illia.aethyra;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AethyraIndexApplication {

    public static void main(String[] args) {
        SpringApplication.run(AethyraIndexApplication.class, args);
    }
}

