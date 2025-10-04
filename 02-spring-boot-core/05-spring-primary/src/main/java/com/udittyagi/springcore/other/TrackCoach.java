package com.udittyagi.springcore.other;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class TrackCoach implements Coach{
    @Override
    public String getExercise() {
        return "Run Hard 5K!!!";
    }
}
