package com.aipromptmanager.backend.repository;

import com.aipromptmanager.backend.dto.PromptResponse;
import com.aipromptmanager.backend.model.Prompt;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class PromptRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Prompt> promptRowMapper = (rs, rowNum) ->
            new Prompt(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("ai_model_id"),
                    rs.getInt("category_id"),
                    rs.getString("title"),
                    rs.getString("content"),
                    rs.getString("description"),
                    rs.getBigDecimal("success_rate"),
                    rs.getTimestamp("created_at").toLocalDateTime(),
                    rs.getTimestamp("updated_at").toLocalDateTime()
            );

    private final RowMapper<PromptResponse> promptResponseRowMapper = (rs, rowNum) ->
            new PromptResponse(
                    rs.getInt("id"),
                    rs.getInt("ai_model_id"),
                    rs.getInt("category_id"),
                    rs.getString("provider"),
                    rs.getString("model_name"),
                    rs.getString("category"),
                    rs.getString("title"),
                    rs.getString("content"),
                    rs.getString("description"),
                    rs.getBigDecimal("success_rate"),
                    rs.getTimestamp("created_at").toLocalDateTime(),
                    rs.getTimestamp("updated_at").toLocalDateTime()
            );

    public PromptRepository(JdbcTemplate jdbcTemplate){

        this.jdbcTemplate = jdbcTemplate;

    }


    public List<PromptResponse> findAllByUserId(int userId){

        String sql = """
                SELECT  
                    prompts.id,
                    prompts.ai_model_id,
                    prompts.category_id,
                    prompts.title,
                    prompts.content,
                    prompts.description,
                    prompts.success_rate,
                    prompts.created_at,
                    prompts.updated_at,
                    ai_models.provider,
                    ai_models.model_name,
                    categories.name AS category
                FROM prompts 
                JOIN ai_models
                    ON prompts.ai_model_id = ai_models.id
                JOIN categories
                    ON prompts.category_id = categories.id
                WHERE prompts.user_id = ? ORDER BY created_at DESC
                """;

        return jdbcTemplate.query(sql, promptResponseRowMapper, userId);

    }

    public Optional<PromptResponse> findResponseByIdAndUserId(int id, int userId) {

        String sql = """
                SELECT  
                    prompts.id,
                    prompts.ai_model_id,
                    prompts.category_id,
                    prompts.title,
                    prompts.content,
                    prompts.description,
                    prompts.success_rate,
                    prompts.created_at,
                    prompts.updated_at,
                    ai_models.provider,
                    ai_models.model_name,
                    categories.name AS category
                FROM prompts 
                JOIN ai_models
                    ON prompts.ai_model_id = ai_models.id
                JOIN categories
                    ON prompts.category_id = categories.id
                WHERE prompts.id = ? AND prompts.user_id = ?
                """;

        List<PromptResponse> prompts = jdbcTemplate.query(sql, promptResponseRowMapper, id, userId);

        return prompts.stream().findFirst();
    }

    public Optional<Prompt> findByIdAndUserId(int id, int userId){

        String sql = "SELECT * FROM prompts WHERE id = ? AND user_id = ?";

        List<Prompt> prompts = jdbcTemplate.query(sql, promptRowMapper, id, userId);

        return prompts.stream().findFirst();

    }

    public int savePrompt(Prompt prompt){

        String sql = "INSERT INTO prompts (user_id, ai_model_id, category_id, title, content, description, success_rate) VALUES (?, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection ->{
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, prompt.getUserId());
            ps.setInt(2, prompt.getAiModelId());
            ps.setInt(3, prompt.getCategoryId());
            ps.setString(4, prompt.getTitle());
            ps.setString(5, prompt.getContent());
            ps.setString(6, prompt.getDescription());
            ps.setBigDecimal(7, prompt.getSuccessRate());

            return ps;

        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    public int updatePrompt(Prompt prompt, int userId){

        String sql = "UPDATE prompts SET ai_model_id = ?, category_id = ?, title = ?, content = ?, description = ?, success_rate = ?, updated_at = CURRENT_TIMESTAMP " +
                "WHERE id = ? AND user_id = ?";

        return jdbcTemplate.update(sql, prompt.getAiModelId(), prompt.getCategoryId(), prompt.getTitle(),
                prompt.getContent(), prompt.getDescription(), prompt.getSuccessRate(), prompt.getId(), userId);

    }

    public int deletePrompt(int id, int userId){

        String sql = "DELETE FROM prompts WHERE id = ? AND user_id = ?";

        return jdbcTemplate.update(sql, id, userId);

    }
}
