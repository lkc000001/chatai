package com.chatai.skill;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class NotificationSkill {

	@Tool(description = "Notification")
    public String findNotification(String orderId) {
        return """
               {
                 "orderId": "%s",
                 "status": "SHIPPED",
                 "amount": 1200
               }
               """.formatted(orderId);
    }
	
}
