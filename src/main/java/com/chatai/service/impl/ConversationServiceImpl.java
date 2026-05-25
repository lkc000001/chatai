package com.chatai.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.chatai.dto.ChatRequest;
import com.chatai.dto.ConversationMessage;
import com.chatai.service.ConversationService;

@Service
public class ConversationServiceImpl implements ConversationService {
	
    private final List<ConversationMessage> messages = new ArrayList<>();

    @Override
    public void saveUserMessage(ChatRequest request) {
        messages.add(new ConversationMessage(
                request.sessionId(),
                "USER",
                request.message(),
                LocalDateTime.now()
        ));
    }

    @Override
    public void saveAssistantMessage(String sessionId, String answer) {
        messages.add(new ConversationMessage(
                sessionId,
                "ASSISTANT",
                answer,
                LocalDateTime.now()
        ));
    }

    @Override
    public List<ConversationMessage> findBySessionId(String sessionId) {
        return messages.stream()
                .filter(m -> m.sessionId().equals(sessionId))
                .toList();
    }
}
