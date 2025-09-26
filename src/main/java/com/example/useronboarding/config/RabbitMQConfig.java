package com.example.useronboarding.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Bean
    public Queue approvalQueue() {
        return new Queue("user-approval-queue", true);
    }
}

