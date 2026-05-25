package com.chatai.dto;

public record AgentContext(
        Long agentId,
        String agentCode,
        String name,
        String provider,
        String modelName,
        String systemPrompt,
        Double temperature,
        boolean memoryEnabled,
        boolean ragEnabled
) {}
