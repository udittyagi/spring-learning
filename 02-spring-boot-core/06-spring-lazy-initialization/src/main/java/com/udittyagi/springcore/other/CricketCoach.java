package com.udittyagi.springcore.other;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//Do not apply Primary Annotation to multiple classes of same type (i.e with same interface implementation)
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
