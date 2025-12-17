package com.autoservice.dhivahan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DhivahanApplication {

    public static void main(String[] args) {
        SpringApplication.run(DhivahanApplication.class, args);
    }

}
