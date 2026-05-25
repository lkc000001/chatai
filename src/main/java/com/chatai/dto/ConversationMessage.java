package com.chatai.dto;

import java.time.LocalDateTime;

public record ConversationMessage(
        String sessionId,
        String role,
        String content,
        LocalDateTime createdAt
) {
}
