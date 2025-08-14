package com.example.activity_service.controller;

import com.example.activity_service.dto.ActivityRequest;
import com.example.activity_service.dto.ActivityResponse;
import com.example.activity_service.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities/")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @PostMapping("/register-activity/{userId}")
    private ResponseEntity<ActivityResponse> registerActivity(@PathVariable String userId, @RequestBody ActivityRequest request){
        return ResponseEntity.ok(activityService.registerActivity(userId, request));
    }

    @GetMapping("/user-activity/{userId}")
    private ResponseEntity<List<ActivityResponse>> getUserActivities(@PathVariable String userId){
        return ResponseEntity.ok(activityService.getUserActivities(userId));
    }

    @GetMapping("/activity/{activityId}")
    private ResponseEntity<ActivityResponse> getActivityById(@PathVariable String activityId){
        return ResponseEntity.ok(activityService.getActivitiesById(activityId));
    }

}
