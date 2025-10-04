package com.udittyagi.springcore.other;

import org.springframework.stereotype.Component;

@Component
public class BasketballCoach implements Coach{
    @Override
    public String getExercise() {
        return "Practice batting for 20 mins";
    }
}
