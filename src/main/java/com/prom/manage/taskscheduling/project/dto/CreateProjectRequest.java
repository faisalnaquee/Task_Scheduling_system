package com.prom.manage.taskscheduling.project.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateProjectRequest(
        @NotBlank String title,
        @Min(1) int deadlineDays,
        @NotNull @DecimalMin("0.01") BigDecimal revenue
) {
}

