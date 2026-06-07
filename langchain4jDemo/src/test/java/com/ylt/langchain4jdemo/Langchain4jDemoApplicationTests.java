package com.ylt.langchain4jdemo;

import dev.langchain4j.data.image.Image;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.image.ImageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaImageModel;
import dev.langchain4j.model.output.Response;
import org.junit.jupiter.api.Test;


public class Langchain4jDemoApplicationTests {

    static String MODEL_NAME = "qwen3.5:9b"; // try other local ollama model names
    static String BASE_URL = "http://localhost:11434"; // local ollama base url

    @Test
    public void contextLoads() {
//        ChatModel model = OllamaChatModel.builder()
//                .baseUrl(BASE_URL)
//                .modelName(MODEL_NAME)
//                .think(false)
//                .build();
//        String answer = model.chat("List top 10 cites in China");
//        System.out.println(answer);
//
//        model = OllamaChatModel.builder()
//                .baseUrl(BASE_URL)
//                .modelName(MODEL_NAME)
//                .think(false)
//                .responseFormat(ResponseFormat.JSON)
//                .build();
//
//        String json = model.chat("List top 10 cites in US");
//        System.out.println(json);

    }

}
