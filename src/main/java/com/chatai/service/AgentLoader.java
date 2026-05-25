package com.chatai.service;

import com.chatai.dto.AgentContext;

public interface AgentLoader {
	public AgentContext load(String agentCode);
}
