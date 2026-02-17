package com.prom.manage.taskscheduling.project;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class ProjectRepository {
    private final JdbcTemplate jdbcTemplate;
    private final ProjectRowMapper projectRowMapper = new ProjectRowMapper();

    public ProjectRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Project create(String title, int deadlineDays, java.math.BigDecimal revenue) {
        String sql = "INSERT INTO projects (title, deadline_days, revenue, created_at) VALUES (?, ?, ?, ?) RETURNING id";

        Long id = jdbcTemplate.queryForObject(
                sql,
                Long.class,
                title,
                deadlineDays,
                revenue,
                java.sql.Timestamp.from(Instant.now())
        );
        return getById(Objects.requireNonNull(id)).orElseThrow();
    }

    public List<Project> findAll() {
        return jdbcTemplate.query(
                "SELECT id, title, deadline_days, revenue, created_at FROM projects ORDER BY id DESC",
                projectRowMapper
        );
    }

    public Optional<Project> getById(long id) {
        List<Project> rows = jdbcTemplate.query(
                "SELECT id, title, deadline_days, revenue, created_at FROM projects WHERE id = ?",
                projectRowMapper,
                id
        );
        return rows.stream().findFirst();
    }
}

