package com.example.tutorialjavallm.javallm;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.model.ollama.OllamaChatModel;

import java.util.HashMap;
import java.util.Map;

public class _02_PromptTemplate {
    public static void main(String[] args) {
        ChatLanguageModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2")
                .build();

        String template = "Create a recipe for a {{dishType}} with the following ingredients: {{ingredients}}";
        PromptTemplate promptTemplate = PromptTemplate.from(template);

        Map<String,Object> map = new HashMap<>();
        map.put("dishType","oven dish");
        map.put("ingredients","potato, tomato, feta, olive oil");

        Prompt prompt = promptTemplate.apply(map);

        String response = model.generate(prompt.text());

        System.out.println("Response is"+" "+response);

    }
}
