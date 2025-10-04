package com.udittyagi.springcore.other;

//We will not use @Component annotation, we will configure this using java bean configuration
public class SwimCoach implements Coach{

    public SwimCoach() {
        System.out.println("Inside Constructor: " + getClass().getSimpleName());
    }
    @Override
    public String getExercise() {
        return "Swim for 1000 meter for warmup";
    }
}
