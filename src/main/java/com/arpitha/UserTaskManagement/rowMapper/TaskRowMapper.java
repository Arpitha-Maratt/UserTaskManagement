package com.arpitha.UserTaskManagement.rowMapper;

import com.arpitha.UserTaskManagement.entity.Task;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskRowMapper implements RowMapper {

    @Override
    public Task mapRow(ResultSet rs, int rowNum)
            throws SQLException {

        Task task = new Task();

        task.setId(rs.getInt("id"));
        task.setTitle(rs.getString("title"));
        task.setDescription(rs.getString("description"));
        task.setStatus(rs.getString("status"));
        task.setPriority(rs.getString("priority"));
        task.setScheduledTime(
                rs.getTimestamp("scheduled_time")
                        .toLocalDateTime());

        task.setUserId(rs.getInt("user_id"));

        return task;
    }
}
