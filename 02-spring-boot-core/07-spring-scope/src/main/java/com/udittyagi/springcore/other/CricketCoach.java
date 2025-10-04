package com.udittyagi.springcore.other;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class CricketCoach implements Coach{
    public CricketCoach() {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
    }

    @Override
    public String getExercise() {
        return "Do daily bowling for 15 mins !!!";
    }
}
