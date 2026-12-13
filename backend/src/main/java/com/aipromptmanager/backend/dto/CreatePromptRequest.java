package com.aipromptmanager.backend.dto;

import java.math.BigDecimal;

public class CreatePromptRequest {

    private int aiModelId;
    private int categoryId;
    private String title;
    private String content;
    private String description;
    private BigDecimal successRate;

    public CreatePromptRequest(){

    }

    public int getAiModelId(){
        return this.aiModelId;
    }
    public int getCategoryId(){
        return this.categoryId;
    }
    public String getTitle(){
        return this.title;
    }
    public String getContent(){
        return this.content;
    }
    public String getDescription(){
        return this.description;
    }
    public BigDecimal getSuccessRate(){
        return this.successRate;
    }

    public void setAiModelId(int aiModelId){
        this.aiModelId = aiModelId;
    }
    public void setCategoryId(int categoryId){
        this.categoryId = categoryId;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setContent(String content){
        this.content = content;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setSuccessRate(BigDecimal successRate){
        this.successRate = successRate;
    }

}
