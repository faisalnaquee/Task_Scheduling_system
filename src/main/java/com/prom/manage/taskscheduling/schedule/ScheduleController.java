package com.prom.manage.taskscheduling.schedule;

import com.prom.manage.taskscheduling.schedule.dto.ScheduleResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/schedule")
public class ScheduleController {
    private final SchedulingService schedulingService;

    public ScheduleController(SchedulingService schedulingService) {
        this.schedulingService = schedulingService;
    }

    @GetMapping
    public ScheduleResponse generate() {
        return schedulingService.generateOptimalWeeklySchedule();
    }
}

