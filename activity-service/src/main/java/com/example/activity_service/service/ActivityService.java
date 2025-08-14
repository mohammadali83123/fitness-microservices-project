package com.example.activity_service.service;

import com.example.activity_service.dto.ActivityRequest;
import com.example.activity_service.dto.ActivityResponse;
import com.example.activity_service.model.Activity;
import com.example.activity_service.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserValidationService userValidationService;

    public ActivityResponse registerActivity(String userId, ActivityRequest request){

        boolean isValidUser = userValidationService.validateUser(userId);
        if(!isValidUser){
            throw new RuntimeException("Invalid User: " + userId);
        }
        Activity activity = Activity.builder()
                .userId(userId)
                .activityType(request.getActivityType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startedAt(request.getStartedAt())
                .endedAt(request.getEndedAt())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();

        Activity savedActivity = activityRepository.save(activity);
        return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity savedActivity) {
        ActivityResponse activityResponse = new ActivityResponse();
        activityResponse.setId(savedActivity.getId());
        activityResponse.setUserId(savedActivity.getUserId());
        activityResponse.setActivityType(savedActivity.getActivityType());
        activityResponse.setDuration(savedActivity.getDuration());
        activityResponse.setCaloriesBurned(savedActivity.getCaloriesBurned());
        activityResponse.setStartedAt(savedActivity.getStartedAt());
        activityResponse.setEndedAt(savedActivity.getEndedAt());
        activityResponse.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
        activityResponse.setCreatedAt(savedActivity.getCreatedAt());
        activityResponse.setUpdatedAt(savedActivity.getUpdatedAt());

        return activityResponse;
    }


    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findAllByUserId(userId);

//        approach 1
//        List<ActivityResponse> activityResponses = new ArrayList<>();
//
//        for(Activity i : activities){
//            activityResponses.add(mapToResponse(i));
//        }
//        return activityResponses;

//        approach 2
//        Streams works as conveyor belt means process items one by one, and map send
//        the items one by one to mapToResponse and collect works to collect the items
//        after performing the map function
        return activities.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ActivityResponse getActivitiesById(String activityId) {
        Activity activity = activityRepository.findById(activityId)
                .orElseThrow(() -> new RuntimeException("Activity Not Found"));

        return mapToResponse(activity);
    }
}
