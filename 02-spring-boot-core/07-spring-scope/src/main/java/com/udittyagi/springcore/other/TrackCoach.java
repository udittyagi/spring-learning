package com.udittyagi.springcore.other;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class TrackCoach implements Coach{
    public TrackCoach() {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
    }

    @Override
    public String getExercise() {
        return "Run Hard 5K!!!";
    }
}
