package com.hamidi.activity.mapper;

import com.hamidi.activity.dto.ActivityRequest;
import com.hamidi.activity.dto.ActivityResponse;
import com.hamidi.activity.model.Activity;
import org.springframework.stereotype.Service;

@Service
public class ActivityMapper {

    public Activity toActivity(ActivityRequest request) {
        return Activity.builder()
                .userId(request.userId())
                .type(request.type())
                .duration(request.duration())
                .caloriesBurned(request.caloriesBurned())
                .startTime(request.startTime())
                .additionalMatrics(request.additionalMatrics())
                .build();
    }

    public ActivityResponse toActivityResponse(Activity response) {
        return new ActivityResponse(
                response.getId(),
                response.getUserId(),
                response.getType(),
                response.getDuration(),
                response.getCaloriesBurned(),
                response.getStartTime(),
                response.getAdditionalMatrics(),
                response.getCreatedAt(),
                response.getUpdatedAt()
        );
    }
}
