package com.chatai.service.impl;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.chatai.config.ChatClientFactory;
import com.chatai.dto.AgentContext;
import com.chatai.dto.ChatRequest;
import com.chatai.dto.ChatResponse;
import com.chatai.service.AgentLoader;
import com.chatai.service.AgentRuntimeService;
import com.chatai.service.ConversationService;
import com.chatai.service.RagService;
import com.chatai.service.SkillRegistry;

import lombok.RequiredArgsConstructor;

@Service
//@RequiredArgsConstructor
public class AgentRuntimeServiceImpl implements AgentRuntimeService {

	private final AgentLoader agentLoader;
    //private final ChatClientFactory chatClientFactory;
    private final ConversationService conversationService;
    //private final RagService ragService;
    //private final SkillRegistry skillRegistry;
    private final ChatClient chatClient;
    
    public AgentRuntimeServiceImpl(
            AgentLoader agentLoader,
            ConversationService conversationService,
            ChatClient.Builder chatClientBuilder) {

        this.agentLoader = agentLoader;
        this.conversationService = conversationService;
        this.chatClient = chatClientBuilder.build();
    }
    
	/*@Override
	public ChatResponse chat(ChatRequest request) {
		ChatResponse chat = new ChatResponse("123", "456");
		return chat;
	}*/
	
	/*@Override
	public ChatResponse chat(ChatRequest request) {

        AgentContext context = agentLoader.load(request.agentCode());

        List<Object> tools = skillRegistry.loadTools(context.agentCode());

        String ragContext = "";
        if (context.ragEnabled()) {
            ragContext = ragService.searchContext(request.message(), context.agentCode());
        }

        ChatClient chatClient = chatClientFactory.create(context, tools);

        String systemPrompt = context.systemPrompt();

        if (!ragContext.isBlank()) {
            systemPrompt += "\n\n以下是可參考知識庫內容：\n" + ragContext;
        }

        String answer = chatClient
                .prompt()
                .system(systemPrompt)
                .user(request.message())
                .call()
                .content();

        conversationService.saveUserMessage(request);
        conversationService.saveAssistantMessage(request.sessionId(), answer);

        return new ChatResponse(request.sessionId(), answer);
    }*/
	
    @Override
    public ChatResponse chat(ChatRequest request) {

        AgentContext context = agentLoader.load(request.agentCode());

        conversationService.saveUserMessage(request);

        String answer = chatClient
                .prompt()
                .system(context.systemPrompt())
                .user(request.message())
                .call()
                .content();

        conversationService.saveAssistantMessage(request.sessionId(), answer);

        return new ChatResponse(request.sessionId(), answer);
    }
}
