package com.fooddelivery.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;

@Configuration
@ComponentScan("com.fooddelivery")
public class AppConfig {

    @Bean
    public String applicationName() {
        return "Online Food Delivery Platform";
    }
}
