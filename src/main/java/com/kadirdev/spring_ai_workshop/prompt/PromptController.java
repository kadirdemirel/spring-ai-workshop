package com.kadirdev.spring_ai_workshop.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prompts")
public class PromptController {
    private final ChatClient chatClient;

    public PromptController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        var systemInstructions = """
                You are a customer service assistant for AcmeBank.
                You can only discuss:
                - Account balances and transactions
                - Branch locations and hours
                - General banking services
                                
                If asked about anything else, respond: "I can only help with banking-related questions."
                """;

        return chatClient.prompt()
                .system(systemInstructions)
                .user(message)
                .call()
                .content();
    }
}
