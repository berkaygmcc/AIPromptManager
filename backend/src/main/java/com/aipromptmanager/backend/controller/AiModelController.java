package com.aipromptmanager.backend.controller;

import com.aipromptmanager.backend.model.AiModel;
import com.aipromptmanager.backend.service.AiModelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/ai-models")
public class AiModelController {

    private final AiModelService aiModelService;

    public AiModelController(AiModelService aiModelService){
        this.aiModelService = aiModelService;
    }

    @GetMapping("/providers")
    public List<String> getAllProviders(){
        return aiModelService.getAllProviders();
    }

    @GetMapping("/providers/{provider}")
    public List<AiModel> getModelsByProvider(@PathVariable String provider){
        return aiModelService.getModelsByProvider(provider);
    }

}
