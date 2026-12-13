package com.aipromptmanager.backend.repository;

import com.aipromptmanager.backend.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate){

        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveUser(User user){

        String sql = "INSERT INTO users (username, email, password_hash) VALUES (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getHashPassword());

            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();

    }

    public Optional<User> findByEmail(String email){

        String sql = "SELECT * FROM users WHERE email = ?";

        List<User> users = jdbcTemplate.query(sql, (rs, rowNum) ->
                new User(rs.getInt("id"),
                         rs.getString("username"),
                         rs.getString("email"),
                         rs.getString("password_hash"),
                         rs.getTimestamp("created_at").toLocalDateTime()), email);

        return users.stream().findFirst();
    }

    public Optional<User> findById(int id){
        String sql = "SELECT * FROM users WHERE id = ?";

        List<User> users = jdbcTemplate.query(sql, (rs, rowNum) ->
                new User(rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getTimestamp("created_at").toLocalDateTime()), id);

        return users.stream().findFirst();
    }

    public boolean existsByEmail(String email){

        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, email);

        if(count != null && count > 0){
            return true;
        }

        return false;
    }

    public boolean existsByUsername(String username){

        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);

        if(count != null && count > 0){
            return true;
        }

        return false;
    }
}
