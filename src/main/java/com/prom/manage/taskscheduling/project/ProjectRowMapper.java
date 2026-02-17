package com.prom.manage.taskscheduling.project;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ProjectRowMapper implements RowMapper<Project> {
    @Override
    public Project mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Project(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getInt("deadline_days"),
                rs.getBigDecimal("revenue"),
                rs.getTimestamp("created_at").toInstant()
        );
    }
}

