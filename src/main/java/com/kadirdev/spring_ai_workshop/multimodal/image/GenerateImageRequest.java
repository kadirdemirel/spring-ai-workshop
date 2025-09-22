package com.kadirdev.spring_ai_workshop.multimodal.image;

public record GenerateImageRequest(String prompt,
                                   String model,
                                   Integer width,
                                   Integer height,
                                   String quality,
                                   String style) {
}
