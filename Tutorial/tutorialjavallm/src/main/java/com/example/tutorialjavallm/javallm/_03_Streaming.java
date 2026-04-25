package com.example.tutorialjavallm.javallm;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.model.StreamingResponseHandler;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.model.output.Response;

public class _03_Streaming implements StreamingResponseHandler<AiMessage> {

    static StreamingChatLanguageModel model;

    public static void main(String[] args) {
        model = OllamaStreamingChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2")
                .build();

        model.generate("Tell me about macbook M4", new _03_Streaming());
    }

    @Override
    public void onNext(String token) {
        System.out.print(token);
    }

    @Override
    public void onComplete(Response<AiMessage> response) {
        System.out.println("\n\nStreaming complete.");
    }

    @Override
    public void onError(Throwable throwable) {
        throwable.printStackTrace();
    }
}
