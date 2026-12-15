package com.jaca.controller;

import com.jaca.dto.OrderSupportResponse;
import com.jaca.model.OrderEntity;
import com.jaca.service.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai-support")
public class AiSupportController {

    private JavaTechAIAgent agent;
    private OrderSupportAIAgent orderSupportAIAgent;
    private OrderService orderService;
    private final MySqlChatMemoryStore chatMemoryStore;
    private final SupportRouterService supportRouterService;

    public AiSupportController(
            JavaTechAIAgent agent,
            OrderSupportAIAgent orderSupportAIAgent,
            OrderService orderService,
            MySqlChatMemoryStore chatMemoryStore, SupportRouterService supportRouterService) {
        this.agent = agent;
        this.orderSupportAIAgent = orderSupportAIAgent;
        this.orderService = orderService;
        this.chatMemoryStore = chatMemoryStore;
        this.supportRouterService = supportRouterService;
    }

    @GetMapping
    public String chat(
            @RequestParam String message) {
        return agent.chat(message);
    }

    @GetMapping("/order/noai/{id}")
    public OrderEntity getOrderStatus(
            @PathVariable String id) {
        System.out.println("id: " + id);
        return orderService.getOrderStatus(id);
    }

    @GetMapping("/order")
    public String orderSupport(
            @RequestParam String message) {
        return orderSupportAIAgent.chat(message);
    }

    // Pattern 1 & 2
    @GetMapping("/order/inquiry")
    public String orderInquiry(
            @RequestParam String customerName,
            @RequestParam String orderId,
            @RequestParam String question) {
        return orderSupportAIAgent.handleOrderInquiry(customerName, orderId, question);
    }

    // Pattern 3 - Spring Boot's Jackson serializer will automatically return the Java record as a clean JSON object over REST:
    @GetMapping("/order/structured")
    public OrderSupportResponse structuredOrderSupport(@RequestParam String message) {
        return orderSupportAIAgent.evaluateOrder(message);
    }
    // Instead of plain text, your browser will receive structured JSON ready for a frontend or downstream microservice.

    // Pattern 4: ChatMemory
    @GetMapping("/order/memory")
    public String orderSupportWithMemory(
            @RequestParam String sessionId,
            @RequestParam String message) {
        return orderSupportAIAgent.chatWithMemory(sessionId, message);
    }

    // Controller constructs the prompt as a regular Java String and pass it to the AI Service.
    @GetMapping("/order/inquiry/prompt")
    public String orderInquiryPrompt(
            @RequestParam String customerName,
            @RequestParam String orderId,
            @RequestParam String question) {

        String prompt = "Customer " + customerName
                + " is asking about order " + orderId
                + ": " + question;

        return orderSupportAIAgent.handleOrderInquiryPrompt(prompt);
    }

    // Only checks LangChain4j's in-memory JVM cache
//    @DeleteMapping("/order/memory/{sessionId}")
//    public String clearOrderMemory(@PathVariable String sessionId) {
//        boolean evicted = orderSupportAIAgent.evictChatMemory(sessionId);
//        System.out.println("Evicted " + evicted);
//
//        return evicted
//                ? "Cleared memory for session: " + sessionId
//                : "No active memory found for session: " + sessionId;
//    }

    //
    @DeleteMapping("/order/memory/{sessionId}")
    public String clearOrderMemory(@PathVariable String sessionId) {
        boolean evictedFromRam = orderSupportAIAgent.evictChatMemory(sessionId);
        chatMemoryStore.deleteMessages(sessionId);
        return evictedFromRam
                ? "Cleared RAM and DB memory for session: " + sessionId
                : "Cleared DB memory for session: " + sessionId;
    }

    @GetMapping("/route")
    public Map<String, String> routeSupport(
            @RequestParam(defaultValue = "default-session") String sessionId,
            @RequestParam String message) {
        return supportRouterService.route(sessionId, message);
    }

}
