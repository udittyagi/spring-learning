package com.udittyagi.springcore.other;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach{
    public CricketCoach() {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
    }

    @Override
    public String getExercise() {
        return "Do daily bowling for 15 mins !!!";
    }
}
