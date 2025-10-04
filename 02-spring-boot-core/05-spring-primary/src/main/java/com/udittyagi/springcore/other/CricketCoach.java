package com.udittyagi.springcore.other;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//Do not apply Primary Annotation to multiple classes of same type (i.e with same interface implementation)
@Component
@Primary
public class CricketCoach implements Coach{
    @Override
    public String getExercise() {
        return "Do daily bowling for 15 mins !!!";
    }
}
