package com.example.useronboarding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.useronboarding"})
public class UserOnboardingApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserOnboardingApplication.class, args);
    }
}

