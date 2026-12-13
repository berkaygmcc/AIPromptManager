package com.aipromptmanager.backend.repository;

import com.aipromptmanager.backend.model.AiModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AiModelRepository {

    private final JdbcTemplate jdbcTemplate;

    public AiModelRepository(JdbcTemplate jdbcTemplate){

        this.jdbcTemplate = jdbcTemplate;
    }

    public List<String> findAllProviders(){

        String sql = "SELECT DISTINCT provider FROM ai_models ORDER BY provider";

        return jdbcTemplate.queryForList(sql, String.class);

    }

    public List<AiModel> findModelsByProvider(String provider){

        String sql = "SELECT id, provider, model_name FROM ai_models WHERE provider = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new AiModel(rs.getInt("id"), rs.getString("provider"), rs.getString("model_name")), provider);

    }

}
