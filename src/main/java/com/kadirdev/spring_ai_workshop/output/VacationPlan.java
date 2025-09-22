package com.kadirdev.spring_ai_workshop.output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VacationPlan {
    private final ChatClient chatClient;

    public VacationPlan(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/vacations/unstructured")
    public String unstructured() {
        return chatClient.prompt()
                .user("I want to plan trip to Istanbul. Give me a list of things to do.")
                .call()
                .content();
    }

    @GetMapping("/vacations/structured")
    public Itinerary structured() {
        return chatClient.prompt()
                .user("I want to plan trip to Istanbul. Give me a list of things to do.")
                .call()
                .entity(Itinerary.class);
    }


}
