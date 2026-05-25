package com.chatai.service;

import com.chatai.dto.ChatRequest;
import com.chatai.dto.ChatResponse;

public interface AgentRuntimeService {

	public ChatResponse chat(ChatRequest request);
	
}
