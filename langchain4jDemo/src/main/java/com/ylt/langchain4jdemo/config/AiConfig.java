package com.ylt.langchain4jdemo.config;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.TokenStream;
import dev.langchain4j.service.UserMessage;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    final String BASE_URL = "http://localhost:11434";

    final String MODEL_NAME = "qwen3.5:9b";

    public interface Assistant {
        TokenStream stream(String message);

        String chat(String message);

    }

    @Bean
    public Assistant assistant(OllamaChatModel chatModel, OllamaStreamingChatModel streamingChatModel) {
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        return AiServices.builder(Assistant.class)
                .chatModel(chatModel)
                .streamingChatModel(streamingChatModel)
                .chatMemory(chatMemory)
                .build();
    }

    @Bean
    public OllamaChatModel chatModel() {
        return OllamaChatModel.builder()
                .baseUrl(BASE_URL)
                .think(false)
                .temperature(0.0)
                .modelName(MODEL_NAME)
                .build();
    }

    @Bean
    public OllamaStreamingChatModel streamingChatModel() {
        return OllamaStreamingChatModel.builder()
                .baseUrl(BASE_URL)
                .think(false)
                .temperature(0.1)
                .modelName(MODEL_NAME)
                .build();
    }

    public interface UniqueAssistant {
        TokenStream stream(@MemoryId String id, @UserMessage String message);

        String chat(@MemoryId String id, @UserMessage String message);
    }

    @Bean
    public UniqueAssistant uniqueAssistant(OllamaChatModel chatModel, OllamaStreamingChatModel streamingChatModel) {
        return AiServices.builder(UniqueAssistant.class)
                .chatModel(chatModel)
                .streamingChatModel(streamingChatModel)
                .chatMemoryProvider(id-> MessageWindowChatMemory.builder()
                        .maxMessages(10)
                        .id(id)
                        .build())
                .build();
    }
}
