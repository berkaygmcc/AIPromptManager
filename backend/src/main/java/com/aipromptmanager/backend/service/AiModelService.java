package com.aipromptmanager.backend.service;

import com.aipromptmanager.backend.model.AiModel;
import com.aipromptmanager.backend.repository.AiModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiModelService {

    AiModelRepository aiModelRepository;

    public AiModelService(AiModelRepository aiModelRepository){
        this.aiModelRepository = aiModelRepository;
    }

    public List<String> getAllProviders(){
        return aiModelRepository.findAllProviders();
    }

    public List<AiModel> getModelsByProvider(String provider){
        return aiModelRepository.findModelsByProvider(provider);
    }

}
