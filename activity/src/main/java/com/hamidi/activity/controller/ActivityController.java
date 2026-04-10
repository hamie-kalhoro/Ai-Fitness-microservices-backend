package com.hamidi.activity.controller;

import com.hamidi.activity.dto.ActivityRequest;
import com.hamidi.activity.dto.ActivityResponse;
import com.hamidi.activity.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService service;

    @PostMapping
    public ResponseEntity<ActivityResponse> addActivity(
            @RequestBody ActivityRequest request
    ) {
        return ResponseEntity.ok(service.addActivity(request));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(
            @RequestHeader("X-User-Id") String userId
    ) {
        return ResponseEntity.ok(service.getUserActivities(userId));
    }

    @GetMapping("{activityId}")
    public ResponseEntity<ActivityResponse> getActivityById(
            @PathVariable String activityId
    ) {
        return ResponseEntity.ok(service.getActivityById(activityId));
    }
}
