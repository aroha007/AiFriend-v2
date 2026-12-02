package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

// /api/chat 요청에 의한 AI대화를 처리
@Service
public class AiChatService {
    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder builder) {
        System.out.println("AiChatService: 생성자 실행");
        this.chatClient = builder.build();
        System.out.println("AiChatService: chatClient생성");
    }

public String chat(String question) {
    System.out.println("AiChatController로부터 위임받은 젬마4 ai 서버 연결");
    String chatMessage = chatClient.prompt()
    
        .system("너는 초보 개발자를 돕는 친절한 한국어 AI 코치야. 어려운 용어는 쉬운 " +
                "말로 먼저 설명해.")
        .user(question)
        .call()
        .content();
        System.out.println("젬마4 ai서버와 통신 응답결과");
        System.out.println("위임받은 AiChatController로 결과 반환");
        return chatMessage;
    }
}
