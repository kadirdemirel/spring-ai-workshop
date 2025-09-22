package com.kadirdev.spring_ai_workshop.multimodal.image;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageDetection {

    private final ChatClient chatClient;
    @Value("classpath:/images/switzerland.jpg")
    Resource image;

    public ImageDetection(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/image-to-text")
    public String imageToText() {
        return chatClient.prompt()
                .user(promptUserSpec ->  {
                    promptUserSpec.text("Can you please describe what you see in the following image?");
                    promptUserSpec.media(MimeTypeUtils.IMAGE_JPEG,image);
                })
                .call()
                .content();
    }


}
