package com.aipromptmanager.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PromptResponse {

    private int id;
    private int aiModelId;
    private int categoryId;
    private String provider;
    private String modelName;
    private String category;
    private String title;
    private String content;
    private String description;
    private BigDecimal successRate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PromptResponse(int id, int aiModelId, int categoryId, String provider, String modelName, String category, String title, String content, String description, BigDecimal successRate, LocalDateTime createdAt, LocalDateTime updatedAt){
        this.id = id;
        this.aiModelId = aiModelId;
        this.categoryId = categoryId;
        this.provider = provider;
        this.modelName = modelName;
        this.category = category;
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
    public int getAiModelId() {
        return this.aiModelId;
    }
    public int getCategoryId() {
        return this.categoryId;
    }
    public String getProvider() {
        return this.provider;
    }
    public String getModelName() {
        return this.modelName;
    }
    public String getCategory() {
        return this.category;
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

}
