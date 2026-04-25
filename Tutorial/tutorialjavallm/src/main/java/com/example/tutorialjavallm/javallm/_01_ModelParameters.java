package com.example.tutorialjavallm.javallm;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

import java.time.Duration;

public class _01_ModelParameters {
    public static void main(String[] args) {
        ChatLanguageModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2")
                .temperature(0.3) // Controls how creative/random the response is. Scale is 0.0 to 1.0.
       // 0.0 → very focused, always picks the most likely word. Good for factual answers, code generation.
        // 0.5 → balanced
        // 1.0 → very creative, random, sometimes nonsensical
                .timeout(Duration.ofSeconds(60)) // How long to wait for Ollama to respond before giving up.
                .logRequests(true) // Print the request body
                .logResponses(true) // Print the response from the llm
                .build();

        String answer = model.generate("What is Python");
        System.out.println(answer);
    }
}
