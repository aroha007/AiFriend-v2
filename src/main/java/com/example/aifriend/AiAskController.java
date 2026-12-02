package com.example.aifriend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api")
public class AiAskController {
    private final AiAskService aiAskService;
    private final String defaultQuestion =
    
                            "대한민국의 수도는 " + 
                            "어디인가요";

    private final String defaultRole =
    
            "너는 초보 개발자를 돕는 친절한 한국어 AI 코치야." +
            "어려운 용어는 쉬운 말로 먼저 설명해.";



    public AiAskController(AiAskService aiAskService) {
        this.aiAskService = aiAskService;
    }

    @GetMapping("/ask")
    @ResponseBody
    public String ask(
                    @RequestParam (
                        name = "role", 
                        required = false)
                        String role,
                    @RequestParam (
                        name = "question") 
                        String question)
     {  
        if (role == null || role.isBlank()) {
            role = defaultRole;
        }

        if (question == null || question.isBlank()) {
            question = defaultQuestion;
        }

            return aiAskService.ask(role, question);
    }
}