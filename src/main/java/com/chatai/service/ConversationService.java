package com.chatai.service;

import java.util.List;

import com.chatai.dto.ChatRequest;
import com.chatai.dto.ConversationMessage;

public interface ConversationService {
	
	public void saveUserMessage(ChatRequest request);
	
	public void saveAssistantMessage(String sessionId, String answer);
	
	public List<ConversationMessage> findBySessionId(String sessionId);
}
