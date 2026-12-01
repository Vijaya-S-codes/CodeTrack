
package com.codetrack.codetrack.service;

import com.codetrack.codetrack.entity.DailyActivity;
import com.codetrack.codetrack.repository.DailyActivityRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DailyActivityService {

    private final DailyActivityRepository activityRepository;

    public DailyActivityService(
            DailyActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public DailyActivity saveActivity(
            Long userId,
            LocalDate activityDate,
            int problemsSolved) {

        if (problemsSolved < 0) {
            throw new RuntimeException(
                "Problems solved cannot be negative!");
        }

        DailyActivity activity = activityRepository
                .findByUserIdAndActivityDate(userId, activityDate)
                .orElse(new DailyActivity());

        activity.setUserId(userId);
        activity.setActivityDate(activityDate);
        activity.setProblemsSolved(problemsSolved);

        return activityRepository.save(activity);
    }

    public List<DailyActivity> getUserActivities(Long userId) {
        return activityRepository
                .findByUserIdOrderByActivityDateDesc(userId);
    }
}
