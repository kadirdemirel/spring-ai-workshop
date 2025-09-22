package com.kadirdev.spring_ai_workshop.multimodal.image;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ImageGeneration {
    private final ImageModel imageModel;

    public ImageGeneration(ImageModel imageModel) {
        this.imageModel = imageModel;
    }

    @PostMapping("/generate-image")
    public ResponseEntity<Map<String, String>> generateImage(@RequestBody GenerateImageRequest generateImageRequest) {
        ImageOptions imageOptions = OpenAiImageOptions.builder()
                .model(generateImageRequest.model())
                .width(generateImageRequest.width())
                .height(generateImageRequest.height())
                .quality(generateImageRequest.quality())
                .style(generateImageRequest.style())
                .build();

        ImagePrompt imagePrompt = new ImagePrompt(generateImageRequest.prompt(), imageOptions);
        ImageResponse imageResponse = imageModel.call(imagePrompt);

        String url = imageResponse.getResult().getOutput().getUrl();
        return ResponseEntity.ok(Map.of(
                "prompt", generateImageRequest.prompt(),
                "imageUrl", url
        ));
    }

}
