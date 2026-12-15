package com.jaca.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(
        wiringMode = EXPLICIT,
        chatModel = "ollamaChatModel"
)
@SystemMessage("You are a helpful Java assistant. Keep answers under 4 sentences.")
public interface JavaTechAIAgent {
    String chat(String message);
}

