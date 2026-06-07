package com.ylt.langchain4jdemo.controller;


import com.ylt.langchain4jdemo.config.AiConfig;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.TokenStream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
@Slf4j
public class ChatController {

    @Autowired
    OllamaChatModel ollamaChatModel;

    @Autowired
    AiConfig.Assistant assistant;

    @GetMapping("/chat")
    public String qwChat(@RequestParam(defaultValue = "hello,who are you") String message) {
        System.out.println(message);
        return ollamaChatModel.chat(message);
    }

    @GetMapping(value = "/assistant", produces = "text/stream" + ";charset=UTF-8")
    public Flux<String> assistant(@RequestParam(defaultValue = "hello,who are you") String message) {
        System.out.println(message);
        TokenStream stream = assistant.stream(message);
        return Flux.create(sink -> {
            stream.onPartialResponse(sink::next)
                    .onPartialThinking(s -> sink.next(s.text()))
                    .onError(sink::error)
                    .onCompleteResponse(s -> sink.complete())
                    .start();
        });
    }

}
