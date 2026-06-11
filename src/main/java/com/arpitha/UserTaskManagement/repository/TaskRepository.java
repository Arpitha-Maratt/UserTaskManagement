package com.arpitha.UserTaskManagement.repository;

import com.arpitha.UserTaskManagement.rowMapper.TaskRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import com.arpitha.UserTaskManagement.entity.Task;
@Repository
@RequiredArgsConstructor
public class TaskRepository {

    private final JdbcTemplate jdbcTemplate;

    public int save(Task task) {

        String sql =
                "INSERT INTO tasks(title,description,status,priority,scheduled_time,user_id) VALUES(?,?,?,?,?,?)";

        return jdbcTemplate.update(
                sql,
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getScheduledTime(),
                task.getUserId()
        );
    }

    public Task findById(Integer id) {

        String sql =
                "SELECT * FROM tasks WHERE id=?";

        return (Task) jdbcTemplate.queryForObject(
                sql,
                new TaskRowMapper(),
                id
        );
    }

    public List<Task> findAll() {

        String sql =
                "SELECT * FROM tasks";

        return jdbcTemplate.query(
                sql,
                new TaskRowMapper()
        );
    }

    public int update(Integer id, Task task) {

        String sql =
                "UPDATE tasks SET title=?,description=?,status=?,priority=?,scheduled_time=?,user_id=? WHERE id=?";

        return jdbcTemplate.update(
                sql,
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getScheduledTime(),
                task.getUserId(),
                id
        );
    }

    public int delete(Integer id) {

        String sql =
                "DELETE FROM tasks WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }

    public boolean existsById(Integer id) {

        String sql =
                "SELECT COUNT(*) FROM tasks WHERE id=?";

        Integer count =
                jdbcTemplate.queryForObject(
                        sql,
                        Integer.class,
                        id
                );

        return count != null && count > 0;
    }

    public List<Task> getPendingTasks() {

        String sql =
                "SELECT * FROM tasks WHERE status='PENDING'";

        return jdbcTemplate.query(
                sql,
                new TaskRowMapper()
        );
    }
}
