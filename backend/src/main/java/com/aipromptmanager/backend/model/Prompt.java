package com.aipromptmanager.backend.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Prompt {

    private int id;
    private int userId;
    private int aiModelId;
    private int categoryId;
    private String title;
    private String content;
    private String description;
    private BigDecimal successRate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Prompt(int userId, int aiModelId, int categoryId, String title, String content, String description, BigDecimal successRate){
        this.userId = userId;
        this.aiModelId = aiModelId;
        this.categoryId = categoryId;
        this.title = title;
        this.content = content;
        this.description = description;
        this.successRate = successRate;
    }

    public Prompt(int id, int userId, int aiModelId, int categoryId, String title, String content, String description, BigDecimal successRate, LocalDateTime createdAt, LocalDateTime updatedAt){
        this.id = id;
        this.userId = userId;
        this.aiModelId = aiModelId;
        this.categoryId = categoryId;
        this.title = title;
        this.content = content;
        this.description = description;
        this.successRate = successRate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return this.id;
    }
    public int getUserId() {
        return this.userId;
    }
    public int getAiModelId() {
        return this.aiModelId;
    }
    public int getCategoryId() {
        return this.categoryId;
    }
    public String getTitle() {
        return this.title;
    }
    public String getContent() {
        return this.content;
    }
    public String getDescription() {
        return this.description;
    }
    public BigDecimal getSuccessRate() {
        return this.successRate;
    }
    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setAiModelId(int aiModelId) {
        this.aiModelId = aiModelId;
    }
    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
    public void setSuccessRate(BigDecimal successRate) {
        this.successRate = successRate;
    }
}
