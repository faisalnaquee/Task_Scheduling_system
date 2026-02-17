package com.prom.manage.taskscheduling.schedule.dto;

import com.prom.manage.taskscheduling.project.dto.ProjectResponse;

import java.math.BigDecimal;
import java.util.List;

public record ScheduleResponse(
        List<DayAssignment> week, // always 5 entries (Mon..Fri)
        List<ProjectResponse> scheduledProjects,
        List<ProjectResponse> unscheduledProjects,
        BigDecimal totalRevenue
) {
}

