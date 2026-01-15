package com.example.demo.rest;

import com.example.demo.Coach;
import org.springframework.stereotype.Component;
//Make it available for dependency injection
@Component
public class WaterPoloCoach implements Coach {
    @Override
    public String getDailyWorkout() {
        return "We have a water polo game today";
    }
}
