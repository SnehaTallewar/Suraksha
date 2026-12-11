
package com.suraksha.Suraksha;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SurakshaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SurakshaApplication.class, args);
    }
}
