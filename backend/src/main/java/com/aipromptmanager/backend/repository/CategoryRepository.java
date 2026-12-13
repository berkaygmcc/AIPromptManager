package com.aipromptmanager.backend.repository;

import com.aipromptmanager.backend.model.Category;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public CategoryRepository(JdbcTemplate jdbcTemplate){

        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Category> findAll(){

        String sql = "SELECT id, name FROM categories ORDER BY id";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Category(rs.getInt("id"), rs.getString("name")));

    }

}
