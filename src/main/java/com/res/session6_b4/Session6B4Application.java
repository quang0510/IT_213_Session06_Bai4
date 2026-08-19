package com.res.session6_b4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.res.session6_b4", "com.res.session6_b4.controller", "com.res.session6_b4.config", "com.res.session6_b4.tool"})
public class Session6B4Application {

    public static void main(String[] args) {
        SpringApplication.run(Session6B4Application.class, args);
    }

}
