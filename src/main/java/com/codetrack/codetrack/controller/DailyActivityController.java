
package com.codetrack.codetrack.controller;

import com.codetrack.codetrack.entity.DailyActivity;
import com.codetrack.codetrack.entity.User;
import com.codetrack.codetrack.service.DailyActivityService;
import com.codetrack.codetrack.service.UserService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
public class DailyActivityController {

    private final DailyActivityService activityService;
    private final UserService userService;

    public DailyActivityController(
            DailyActivityService activityService,
            UserService userService) {
        this.activityService = activityService;
        this.userService = userService;
    }

    @PostMapping
    public DailyActivity saveActivity(
            @RequestBody DailyActivity activity,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(
                userDetails.getUsername());

        return activityService.saveActivity(
                user.getUserId(),
                activity.getActivityDate(),
                activity.getProblemsSolved());
    }

    @GetMapping
    public List<DailyActivity> getActivities(
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(
                userDetails.getUsername());

        return activityService.getUserActivities(
                user.getUserId());
    }
}
