package com.arpitha.UserTaskManagement.repository;

import com.arpitha.UserTaskManagement.entity.User;
import com.arpitha.UserTaskManagement.rowMapper.UserRowMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public int save(User user) {

        String sql =
                "INSERT INTO users(username,email) VALUES(?,?)";

        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getEmail()
        );
    }

    public User findById(Integer id) {

        String sql =
                "SELECT * FROM users WHERE id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new UserRowMapper(),
                id
        );
    }

    public List<User> findAll() {

        String sql =
                "SELECT * FROM users";

        return jdbcTemplate.query(
                sql,
                new UserRowMapper()
        );
    }

    public int update(Integer id, User user) {

        String sql =
                "UPDATE users SET username=?,email=? WHERE id=?";

        return jdbcTemplate.update(
                sql,
                user.getUsername(),
                user.getEmail(),
                id
        );
    }

    public int delete(Integer id) {

        String sql =
                "DELETE FROM users WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }

    public boolean existsById(Integer id) {

        String sql =
                "SELECT COUNT(*) FROM users WHERE id=?";

        Integer count =
                jdbcTemplate.queryForObject(
                        sql,
                        Integer.class,
                        id
                );

        return count != null && count > 0;
    }
}