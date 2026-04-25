package com.example.tutorialjavallm.javallm;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import static java.time.Duration.ofSeconds;


import dev.langchain4j.model.chat.ChatLanguageModel;

import java.util.stream.DoubleStream;

public class _00_HelloWorld {
    public static  void main(String[] args) {
        ChatLanguageModel model = OllamaChatModel.builder()
                        .baseUrl("http://localhost:11434")
                                .modelName("llama3.2")
                                        .build();

        String answer = model.generate("What is Python");
        System.out.println(answer);
    }
}
