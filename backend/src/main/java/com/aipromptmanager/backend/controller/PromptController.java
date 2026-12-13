package com.aipromptmanager.backend.controller;

import com.aipromptmanager.backend.dto.CreatePromptRequest;
import com.aipromptmanager.backend.dto.PromptResponse;
import com.aipromptmanager.backend.dto.RegisterRequest;
import com.aipromptmanager.backend.dto.UpdatePromptRequest;
import com.aipromptmanager.backend.model.Prompt;
import com.aipromptmanager.backend.service.PromptService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/prompts")
public class PromptController {

    private final PromptService promptService;

    public PromptController(PromptService promptService){
        this.promptService = promptService;
    }

    private int getLoggedUserId(HttpServletRequest httpRequest){

        HttpSession session = httpRequest.getSession(false);

        if(session == null){
            throw new RuntimeException("Session not found.");
        }

        Object userIdObject = session.getAttribute("userId");

        if(userIdObject == null){
            throw new RuntimeException("Session not found.");
        }

        int userId = (Integer) userIdObject;

        return userId;
    }

    @GetMapping
    public List<PromptResponse> getAllPrompts(HttpServletRequest httpRequest){

        int userId = getLoggedUserId(httpRequest);

        return promptService.getAllPrompts(userId);
    }

    @GetMapping("/{id}")
    public PromptResponse getPromptById(@PathVariable int id, HttpServletRequest httpRequest){

        int userId = getLoggedUserId(httpRequest);

        return promptService.getPromptById(id, userId);
    }

    @PostMapping
    public int createPrompt(@RequestBody CreatePromptRequest request, HttpServletRequest httpRequest){

        int userId = getLoggedUserId(httpRequest);

        return promptService.createPrompt(userId, request.getAiModelId(), request.getCategoryId(), request.getTitle(), request.getContent(), request.getDescription(), request.getSuccessRate());
    }

    @PutMapping("/{id}")
    public void updatePrompt(@PathVariable int id, @RequestBody UpdatePromptRequest request, HttpServletRequest httpRequest){

        int userId = getLoggedUserId(httpRequest);

        promptService.updatePrompt(id, userId, request.getAiModelId(), request.getCategoryId(), request.getTitle(), request.getContent(), request.getDescription(), request.getSuccessRate());

    }

    @DeleteMapping("/{id}")
    public void deletePrompt(@PathVariable int id, HttpServletRequest httpRequest){

        int userId = getLoggedUserId(httpRequest);

        promptService.deletePrompt(id, userId);

    }


}
