package com.udittyagi.springcore.rest;

import com.udittyagi.springcore.other.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private Coach coach;

    //    @Qualifier(<spring_bean_id>) --> spring_bean_id == className with first letter lowercase
    @Autowired
    public DemoController(@Qualifier("cricketCoach") Coach coach) {
        System.out.println("Calling Constructor " + getClass().getSimpleName());
        this.coach = coach;
    }

    @GetMapping("/getexercise")
    public String getExercise() {
        return coach.getExercise();
    }

}
