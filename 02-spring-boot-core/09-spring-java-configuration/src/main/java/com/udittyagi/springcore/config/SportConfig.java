package com.udittyagi.springcore.config;

import com.udittyagi.springcore.other.Coach;
import com.udittyagi.springcore.other.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {
    @Bean
    public Coach swimCoach() {
        return new SwimCoach();
    }
}
