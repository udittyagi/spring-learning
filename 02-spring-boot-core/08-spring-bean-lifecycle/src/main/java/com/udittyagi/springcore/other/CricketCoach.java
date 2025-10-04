package com.udittyagi.springcore.other;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach{
    public CricketCoach() {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
    }

    @PostConstruct
    public void initSetupStuff() {
        System.out.println("Inside initSetupStuff: " + getClass().getSimpleName());
    }

    @PreDestroy
    public void cleanStuff() {
        System.out.println("Inside cleanStuff: " + getClass().getSimpleName());
    }
    @Override
    public String getExercise() {
        return "Do daily bowling for 15 mins !!!";
    }
}
