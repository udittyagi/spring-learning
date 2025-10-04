package com.udittyagi.springcore.rest;

import com.udittyagi.springcore.other.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private Coach coach;

    //If we have only one constructor then @Autowired is not required
    @Autowired
    public DemoController(Coach coach) {
        this.coach = coach;
    }

    @GetMapping("/getexercise")
    public String getExercise() {
        return coach.getExercise();
    }
}
