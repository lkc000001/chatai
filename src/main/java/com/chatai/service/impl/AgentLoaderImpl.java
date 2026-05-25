package com.chatai.service.impl;

import org.springframework.stereotype.Service;

import com.chatai.dto.AgentContext;
import com.chatai.enums.ErrorCode;
import com.chatai.exception.BusinessException;
import com.chatai.service.AgentLoader;

@Service
public class AgentLoaderImpl implements AgentLoader{
	
	@Override
	public AgentContext load(String agentCode) {

		if ("java-agent".equals(agentCode)) {
	        return new AgentContext(
	        		1L,
	                "java-agent",
	                "Java 開發助手",
	                "OPENAI",
	                "gpt-4.1-mini",
	                "你是資深 Java/Spring Boot 工程師，回答要務實，優先給可執行範例。",
	                0.2,
	                true,
	                false
	        );
		}

        if ("notification-agent".equals(agentCode)) {
            return new AgentContext(
            		2L,
                    "notification-agent",
                    "訊息中心 Agent",
                    "OPENAI",
                    "gpt-4.1-mini",
                    "你是企業訊息中心 Agent，協助處理 SMS、Email、LINE、Firebase 通知。",
                    0.2,
                    true,
                    false
            );
        }

        throw new BusinessException(ErrorCode.AGENT_NOT_FOUND);
    }
}
