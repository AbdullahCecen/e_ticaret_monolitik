package com.abdullah.e_ticaret;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.abdullah.e_ticaret")
public class EticaretApplication {
    public static void main(String[] args) {
        SpringApplication.run(EticaretApplication.class, args);
    }
}