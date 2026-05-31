package com.mcp.app.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final ChatClient chatClient;

    public AiController(ChatClient.Builder chatClientBuilder,
                        ToolCallbackProvider toolCallbackProvider) {

        this.chatClient = chatClientBuilder
                .defaultToolCallbacks(toolCallbackProvider)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }

    @PostMapping("/chat")
    public ResponseEntity<String> getAiResponse(
            @RequestParam String query) {

        String response = chatClient.prompt()
                .user(query)
                .call()
                .content();

        return ResponseEntity.ok(response);
    }
}