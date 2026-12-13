package com.aipromptmanager.backend.model;

public class AiModel {

    private int id;
    private String provider;
    private String modelName;

    public AiModel(int id, String provider, String modelName){
        this.id = id;
        this.provider = provider;
        this.modelName = modelName;
    }

    public int getId(){
        return this.id;
    }
    public String getProvider(){
        return this.provider;
    }
    public String getModelName(){
        return this.modelName;
    }
}
