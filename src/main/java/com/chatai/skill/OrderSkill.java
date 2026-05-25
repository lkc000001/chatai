package com.chatai.skill;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class OrderSkill {

    @Tool(description = "根據訂單編號查詢訂單資料")
    public String findOrder(String orderId) {
        return """
               {
                 "orderId": "%s",
                 "status": "SHIPPED",
                 "amount": 1200
               }
               """.formatted(orderId);
    }
}
