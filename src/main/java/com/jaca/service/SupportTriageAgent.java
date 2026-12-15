package com.jaca.service;

import com.jaca.model.SupportCategory;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;
import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(
        wiringMode = EXPLICIT,
        chatModel = "ollamaChatModel"
)
public interface SupportTriageAgent {

    @SystemMessage("""
            Classify the user's message into one of the following categories:
            - ORDER_SUPPORT: Questions about orders, delivery status, tracking, cancellations, refunds, or store return policies.
            - GENERAL_TECH: Questions about Java, programming, general knowledge, or anything unrelated to customer orders and store policies.
            """)
    SupportCategory classify(String message);
}
