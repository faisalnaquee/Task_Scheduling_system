package com.prom.manage.taskscheduling.project;

import java.math.BigDecimal;
import java.time.Instant;

public record Project(
        long id,
        String title,
        int deadlineDays,
        BigDecimal revenue,
        Instant createdAt
) {
}

