package com.udittyagi.springcore.other;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach{
    @Override
    public String getExercise() {
        return "Do daily bowling for 15 mins !!!";
    }
}
