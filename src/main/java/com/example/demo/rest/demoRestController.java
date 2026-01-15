package com.example.demo.rest;

import com.example.demo.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class demoRestController {
    //define private field for the dependency
    private Coach mycoach;
    @Autowired
    public demoRestController(Coach theCoach){
        mycoach = theCoach;
    }
    //Injecting properties
    @Value("${coach.name}")
    private String coachName;
    @Value("${team.name}")
    private String teamName;
    @GetMapping("/dailyWorkout")
    public String getDailyWorkOut(){
        return mycoach.getDailyWorkout() + "!!!!!!!!!!! nowwwwwwwwwwww";
    }
    @GetMapping("/teamInfo")
    public String teamInfo(){
        return "Team Name is : " + teamName + "\n" + "Coach Name is : " +coachName;
    }
    @GetMapping("/")
    public String Home(){
        return "Welcome to home page";
    }
}

