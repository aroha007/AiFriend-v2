package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service 


public class AiAskService {
    private final ChatClient chatClient;

    public AiAskService(ChatClient.Builder builder) {
    this.chatClient = builder.build();
}
    public String ask(String role, String question) {
        
       return chatClient.prompt()
                        .system(role)
                        .user(question)
                        .call()
                        .content();
    }
    
}
