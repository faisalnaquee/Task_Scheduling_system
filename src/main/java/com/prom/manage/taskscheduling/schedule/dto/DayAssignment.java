package com.prom.manage.taskscheduling.schedule.dto;

import com.prom.manage.taskscheduling.project.dto.ProjectResponse;

import java.time.DayOfWeek;

public record DayAssignment(
        DayOfWeek day,
        int slot, // 1..5 (Mon..Fri)
        ProjectResponse project // nullable when no project scheduled that day
) {
}

