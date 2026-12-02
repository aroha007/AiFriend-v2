package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ChatController {

    // 1. 채팅 클라이언트(챗봇웹하면같은) 선언
    private final ChatClient chatClient;

    // 2. 생성자에서 채팅클라이언트 초기화
    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // 3. Get방법 채팅매핑함수 정의
    // 웹브라우저의 질문을 받는다.
    @GetMapping("/chat")
    public String chat() {

        // 4. 채팅프롬프트 변수 선언
        // 5. 시스템 프롬프트 작성 및 등록
        var prompt = chatClient.prompt();
        // 6. 유저 프롬프트(실제 하고 질문) 작성 및 등록
        String question = "안녕하세요";
        var aiRequest = prompt.user(question);
        // 7. AI서버로 전송 응답대기
        var result = aiRequest.call();
        // 8. ai응답내용 출력
        String callContent = result.content();
        // 9. 또는 요청한 웹브라우저(웹클라이언트)에게 ai 결과 응답보냄
        return callContent;
    }

    @GetMapping("/talk")
    public String talk( 
        @RequestParam(name = "question")
        String question
        
    ) {
        // 1. 프롬프트 객체를 만듬
        // 2. 시스템 프롬프트로 AI 역할 설정
        // 3. 유저 프롬프트로 유저의 실제 AI 질문 설정
        // 4. AI 서버로 프롬프트 전송 그리고 응답대기
        // 5. 응답결과 리턴
        String role = "당신은 초보 개발자를 돕는 친절한" +
                "한국어 코치야. 어려운 용어는 먼저" +
                "풀어서 설명해줘";
        
        return chatClient
                .prompt()
                .system(role)
                .user(question)
                .call()
                .content();
    }

}
