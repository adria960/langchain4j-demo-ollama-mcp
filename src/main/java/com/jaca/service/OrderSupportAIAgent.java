package com.jaca.service;

import com.jaca.dto.OrderSupportResponse;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.memory.ChatMemoryAccess;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

// To isolate tools per agent in production, switch to explicit wiring.
@AiService(
        wiringMode = EXPLICIT,
        chatModel = "ollamaChatModel",
        tools = "orderTools",
        chatMemoryProvider = "chatMemoryProvider",
        contentRetriever = "contentRetriever"
)
public interface OrderSupportAIAgent extends ChatMemoryAccess {

    @SystemMessage("""
            You are an ecommerce customer support assistant.
            
            When a customer asks about an order,
            use the available tools to get the real order information.
            
            Do not invent order status.
            Keep your response concise and helpful.
            """)
    String chat(String message);

    // Pattern 1 - Explicit Tool Wiring &
    // Pattern 2 - @UserMessage with prompt variable
    @SystemMessage("""
            You are an ecommerce customer support assistant.
            Use the available tools to get the real order information.
            Address the customer politely by name.
            Do not invent order status. Keep your response concise.
            """)
    @UserMessage("Customer {{customerName}} is asking about order {{orderId}}: {{question}}")
    String handleOrderInquiry(
            @V("customerName") String customerName,
            @V("orderId") String orderId,
            @V("question") String question
    );

    // Pattern 3 - Structured Outputs with a Java record
    @SystemMessage("""
            You are an ecommerce customer support assistant.
            Use the available tools to get the real order information.
            Do not invent order status.
            """)
    OrderSupportResponse evaluateOrder(String message);

    // Pattern 4 - ChatMemory
    @SystemMessage("""
            You are an ecommerce customer support assistant.
            Use the available tools to get the real order information.
            Do not invent order status. Keep your response concise and helpful.
            """)
    String chatWithMemory(@MemoryId String sessionId, @UserMessage String message);

    // Pattern 2 - Prompt constructed in controller as input for
    @SystemMessage("You are an ecommerce customer support assistant.")
    String handleOrderInquiryPrompt(@UserMessage String prompt);

}


/* Pattern 2
    Yes, placing both @SystemMessage and @UserMessage directly above handleOrderInquiry scopes them strictly to that method.
    In LangChain4j, those two annotations map directly to the two distinct message roles in the LLM chat protocol:
        • @SystemMessage (role: "system"):
                Sets the agent's behavior, rules, and instructions
                (e.g., "Use tools, address the customer politely by name").
        • @UserMessage (role: "user"):
                Formats the actual incoming request payload by injecting your Java arguments into the {{...}} placeholders.

    (Tip: If multiple methods on OrderSupportAIAgent share the exact same rules, you can move @SystemMessage above the interface declaration instead, and each method will inherit it automatically while keeping its own @UserMessage template).
    Try running handleOrderInquiry and let me know how it behaves, or whenever you're ready to move on to Pattern 3 (Structured Outputs with a Java record).

 */