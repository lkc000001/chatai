package com.chatai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chatai.dto.AppResponse;
import com.chatai.dto.ChatRequest;
import com.chatai.dto.ChatResponse;
import com.chatai.service.AgentRuntimeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final AgentRuntimeService agentRuntimeService;

	@PostMapping
    public ResponseEntity<AppResponse<ChatResponse>> chat(@RequestBody ChatRequest request) {
    	
    	ChatResponse response = agentRuntimeService.chat(request);

        return ResponseEntity.ok(
                AppResponse.success(response)
        );
    }
}
