package com.prom.manage.taskscheduling.project.dto;

import com.prom.manage.taskscheduling.project.Project;

import java.math.BigDecimal;
import java.time.Instant;

public record ProjectResponse(
        long id,
        String title,
        int deadlineDays,
        BigDecimal revenue,
        Instant createdAt
) {
    public static ProjectResponse from(Project p) {
        return new ProjectResponse(p.id(), p.title(), p.deadlineDays(), p.revenue(), p.createdAt());
    }
}

