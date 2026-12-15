package com.jaca.dto;

import dev.langchain4j.model.output.structured.Description;

public record OrderSupportResponse(
        @Description("The order ID, e.g., ORD-1001")
        String orderId,

        @Description("The current status from the database, e.g., SHIPPED, DELAYED, CANCELLED")
        String currentStatus,

        @Description("True if the order is DELAYED or ON_HOLD and needs follow-up, otherwise false")
        boolean actionRequired,

        @Description("A polite, concise message explaining the order status to the customer")
        String customerMessage
) {
}
