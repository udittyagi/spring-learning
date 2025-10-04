package com.udittyagi.springcore.other;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class BasketballCoach implements Coach{
    public BasketballCoach() {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
    }
    @Override
    public String getExercise() {
        return "Practice batting for 20 mins";
    }
}
