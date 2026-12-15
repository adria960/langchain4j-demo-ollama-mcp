package com.jaca.service;

import com.jaca.model.SupportCategory;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class SupportRouterService {

    private final SupportTriageAgent triageAgent;
    private final OrderSupportAIAgent orderSupportAgent;
    private final JavaTechAIAgent javaTechAgent;

    public SupportRouterService(
            SupportTriageAgent triageAgent,
            OrderSupportAIAgent orderSupportAgent,
            JavaTechAIAgent javaTechAgent) {
        this.triageAgent = triageAgent;
        this.orderSupportAgent = orderSupportAgent;
        this.javaTechAgent = javaTechAgent;
    }

//   Tested with this - logs are saved for this code - not for the switch in return below!!!
//    public Map<String, String> route(String sessionId, String message) {
//        SupportCategory category = triageAgent.classify(message);
//        System.out.println("TRIAGE ROUTED TO -> " + category);
//
//        String reply = switch (category) {
//            case ORDER_SUPPORT -> orderSupportAgent.chatWithMemory(sessionId, message);
//            case GENERAL_TECH -> javaTechAgent.chat(message);
//        };
//
//        return Map.of(
//                "routedTo", category.name(),
//                "sessionId", sessionId,
//                "reply", reply
//        );
//    }

    public Map<String, String> route(String sessionId, String message) {
        SupportCategory category = triageAgent.classify(message);
        System.out.println("TRIAGE ROUTED TO -> " + category);

        return switch (category) {
            case ORDER_SUPPORT -> Map.of(
                    "routedTo", category.name(),
                    "sessionId", sessionId,
                    "reply", orderSupportAgent.chatWithMemory(sessionId, message)
            );
            case GENERAL_TECH -> Map.of(
                    "routedTo", category.name(),
                    "reply", javaTechAgent.chat(message)
            );
        };
    }

}
