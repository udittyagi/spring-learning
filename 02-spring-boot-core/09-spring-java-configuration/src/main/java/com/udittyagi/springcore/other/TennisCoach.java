package com.udittyagi.springcore.other;

import org.springframework.stereotype.Component;

@Component
public class TennisCoach implements Coach {
    public TennisCoach() {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
    }
    @Override
    public String getExercise() {
        return "Practice Tennis back hand for 30 mins!!!";
    }
}
