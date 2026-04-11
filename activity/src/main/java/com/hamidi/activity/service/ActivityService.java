package com.hamidi.activity.service;

import com.hamidi.activity.dto.ActivityRequest;
import com.hamidi.activity.dto.ActivityResponse;
import com.hamidi.activity.mapper.ActivityMapper;
import com.hamidi.activity.model.Activity;
import com.hamidi.activity.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository repository;
    private final ActivityMapper mapper;
    private final UserValidationService userValidationService;

    public ActivityResponse addActivity(ActivityRequest request) throws RuntimeException {
        boolean isValidUser = userValidationService.validateUser(
                mapper.toActivity(request)
                        .getUserId()
        );
        if (!isValidUser) {
            throw new RuntimeException("User not found or invalid");
        }
        Activity activity = repository.save(mapper.toActivity(request));
        return mapper.toActivityResponse(activity);
    }

    public List<ActivityResponse> getUserActivities(Long userId) {
        List<Activity> activities = repository.findByUserId(userId);
        return activities.stream().map(mapper::toActivityResponse)
                .toList();
    }

    public ActivityResponse getActivityById(String activityId) {
        return repository.findById(activityId)
                .map(mapper::toActivityResponse)
                .orElseThrow(() -> new RuntimeException("Activity not found"));
    }
}
