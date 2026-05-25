package com.chatai.dto;

public record ChatRequest(
        String userId,
        String sessionId,
        String agentCode,
        String message
) {}
