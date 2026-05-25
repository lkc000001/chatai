package com.chatai.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

import com.chatai.dto.AgentContext;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ChatClientFactory {

    private final ChatClient.Builder chatClientBuilder;

    public ChatClient create(AgentContext context, List<Object> tools) {

        return chatClientBuilder
                .defaultTools(tools.toArray())
                .build();
    }
}
