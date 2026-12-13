package com.aipromptmanager.backend.service;

import com.aipromptmanager.backend.dto.PromptResponse;
import com.aipromptmanager.backend.model.Prompt;
import com.aipromptmanager.backend.repository.PromptRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.awt.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PromptService {

    PromptRepository promptRepository;

    public PromptService(PromptRepository promptRepository){
        this.promptRepository = promptRepository;
    }

    public List<PromptResponse> getAllPrompts(int userId){
        return promptRepository.findAllByUserId(userId);
    }

    public PromptResponse getPromptById(int promptId, int userId){
        Optional<PromptResponse> prompt =  promptRepository.findResponseByIdAndUserId(promptId, userId);

        if(prompt.isEmpty()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Prompt not found.");
        }

        return prompt.get();
    }

    public int createPrompt(int userId, int aiModelId, int categoryId, String title, String content, String description, BigDecimal successRate){

        checkValues(title, content, successRate);

        Prompt prompt = new Prompt(userId, aiModelId, categoryId, title, content, description, successRate);

        return promptRepository.savePrompt(prompt);
    }

    public void updatePrompt(int promptId, int userId, int aiModelId, int categoryId, String title, String content, String description, BigDecimal successRate){

        checkValues(title, content, successRate);

        Optional<Prompt> prompt = promptRepository.findByIdAndUserId(promptId, userId);

        if(prompt.isEmpty()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Prompt not found.");
        }

        prompt.get().setAiModelId(aiModelId);
        prompt.get().setCategoryId(categoryId);
        prompt.get().setTitle(title);
        prompt.get().setContent(content);
        prompt.get().setDescription(description);
        prompt.get().setSuccessRate(successRate);

        int affectedRows = promptRepository.updatePrompt(prompt.get(), userId);

        if(affectedRows == 0){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Failed to update prompt.");
        }
    }

    public void deletePrompt(int promptId, int userId){

        int affectedRows = promptRepository.deletePrompt(promptId, userId);

        if(affectedRows == 0){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Failed to delete prompt.");
        }

    }

    private void checkValues(String title, String content, BigDecimal successRate){

        if(title == null || title.isBlank()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Prompt title cannot be empty.");
        }
        if(content == null || content.isBlank()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Prompt content cannot be empty.");
        }

        if(successRate == null){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Success Rate is required.");
        }

        if(successRate.compareTo(BigDecimal.ZERO) < 0 || successRate.compareTo(new BigDecimal("100")) > 0){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Success Rate must be between 0 and 100.");
        }

    }



}
