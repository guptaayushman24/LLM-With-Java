package com.example.tutorialjavallm.javallm;

// Flow => System Message (Prompt) => Add the system message (prompt) in chatMemory => UserMessage1 => Add usermesage1 in the chat Memory => Generate AI message
// => add that message in chat => Add usermesage1 in the chat Memory => Generate AI message => Add the message in the chatMemory

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.memory.chat.TokenWindowChatMemory;
import dev.langchain4j.model.StreamingResponseHandler;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.model.output.Response;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import static dev.langchain4j.data.message.UserMessage.userMessage;

public class _04_Memory {
    static String modelName = "llama3.2";
    public static AiMessage streamChat (StreamingChatLanguageModel model,ChatMemory chatMemory) throws ExecutionException,InterruptedException{
        CompletableFuture<AiMessage> futureAiMessage = new CompletableFuture<>();

        StreamingResponseHandler<AiMessage> handler = new StreamingResponseHandler<AiMessage>() {

            @Override
            public void onNext(String token) {
                System.out.print(token);
            }

            @Override
            public void onError(Throwable error) {
                futureAiMessage.completeExceptionally(error);
                System.err.println("Error: " + error.getMessage());
            }

            @Override
            public void onComplete(Response<AiMessage> response) {
                System.out.println("\n--- Done ---");
                futureAiMessage.complete(response.content());
            }
        };

        model.generate(chatMemory.messages(), handler);
        return futureAiMessage.get();
    }
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        StreamingChatLanguageModel model = OllamaStreamingChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName(modelName)
                .build();

        // ChatMemory chatMemory = TokenWindowChatMemory.withMaxTokens(1000, new OpenAiTokenizer()); It is basis on the token
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10); // Will remember the 10 message old message will get deleted

        // In future we will use pdf,excel,csv or any other data source instead of hardcoding
        SystemMessage systemMessage = SystemMessage.from("You are a senior developer explaining to another senior developer, \"\n" +
                "                        + \"the project you are working on is an e-commerce platform with Java back-end, \" +\n" +
                "                        \"Oracle database, and Spring Data JPA");

        chatMemory.add(systemMessage);

        UserMessage userMessage1 = userMessage("How do I optimize database queries for a large-scale e-commerce platform? \"\n" +
                "                        + \"Answer short in three to five lines maximum.");

        chatMemory.add(userMessage1);

        System.out.println("[User]: " + userMessage1.singleText());
        System.out.print("[LLM]: ");

        AiMessage aiMessage1 = streamChat(model,chatMemory); // These response is from llm
        chatMemory.add(aiMessage1);

        UserMessage userMessage2 = userMessage(
                "Give a concrete example implementation of the first point? " +
                        "Be short, 10 lines of code maximum.");
        chatMemory.add(userMessage2);

        System.out.println("\n\n[User]: " + userMessage2.singleText());
        System.out.print("[LLM]: ");

        AiMessage aiMessage2 = streamChat(model, chatMemory); // These response is from llm
        chatMemory.add(aiMessage2);


    }
}


