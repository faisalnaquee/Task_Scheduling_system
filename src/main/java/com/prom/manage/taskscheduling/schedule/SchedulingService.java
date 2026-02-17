package com.prom.manage.taskscheduling.schedule;

import com.prom.manage.taskscheduling.project.Project;
import com.prom.manage.taskscheduling.project.ProjectRepository;
import com.prom.manage.taskscheduling.project.dto.ProjectResponse;
import com.prom.manage.taskscheduling.schedule.dto.DayAssignment;
import com.prom.manage.taskscheduling.schedule.dto.ScheduleResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class SchedulingService {
    public static final int MAX_DAYS = 5; // Monday..Friday

    private final ProjectRepository projectRepository;

    public SchedulingService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    /**
     * Greedy optimal schedule for unit-duration jobs with deadlines.
     * Slots: 1..5 correspond to Monday..Friday.
     */
    public ScheduleResponse generateOptimalWeeklySchedule() {
        List<Project> all = projectRepository.findAll();

        List<Project> sorted = all.stream()
                .sorted(Comparator.comparing(Project::revenue).reversed())
                .toList();

        Project[] slotToProject = new Project[MAX_DAYS + 1]; // ignore index 0
        boolean[] taken = new boolean[MAX_DAYS + 1];

        List<Project> scheduled = new ArrayList<>();
        List<Project> unscheduled = new ArrayList<>();

        for (Project p : sorted) {
            int deadline = Math.min(Math.max(p.deadlineDays(), 1), MAX_DAYS);
            int slot = findLatestFreeSlot(taken, deadline);
            if (slot == -1) {
                unscheduled.add(p);
                continue;
            }
            taken[slot] = true;
            slotToProject[slot] = p;
            scheduled.add(p);
        }

        List<DayAssignment> week = new ArrayList<>(MAX_DAYS);
        BigDecimal total = BigDecimal.ZERO;

        for (int slot = 1; slot <= MAX_DAYS; slot++) {
            DayOfWeek day = DayOfWeek.of(slot); // 1=Mon .. 5=Fri
            Project p = slotToProject[slot];
            ProjectResponse pr = (p == null) ? null : ProjectResponse.from(p);
            week.add(new DayAssignment(day, slot, pr));
            if (p != null) total = total.add(p.revenue());
        }

        return new ScheduleResponse(
                week,
                scheduled.stream().map(ProjectResponse::from).toList(),
                unscheduled.stream().map(ProjectResponse::from).toList(),
                total
        );
    }

    private static int findLatestFreeSlot(boolean[] taken, int deadlineInclusive) {
        for (int s = deadlineInclusive; s >= 1; s--) {
            if (!taken[s]) return s;
        }
        return -1;
    }
}

