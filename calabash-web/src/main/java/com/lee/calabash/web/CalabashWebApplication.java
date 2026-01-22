package com.lee.calabash.web;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableDubbo
@ComponentScan(value={"com.lee.af.dubbo.service","com.lee.calabash.web.**"})
public class CalabashWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(CalabashWebApplication.class, args);
    }
}
