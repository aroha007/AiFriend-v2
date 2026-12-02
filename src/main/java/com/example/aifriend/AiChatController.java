package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

// 요청한 웹브라우저에 문자열을 응답합니다.

@RestController
// 클래스 범위의 매핑함수가 선언되면
// 컨트롤러를 찾는 부모서브폴더 공통주소
// http://localhost/api 주소가 자동생성
@RequestMapping("/api")
public class AiChatController {
    // 스프링웹서버가 ai클라이언트 역할을 할 변수 ChatClient

    // ai채팅전문가 고용하여 ai채팅 위임
    private final AiChatService aiChatService;

    public AiChatController(AiChatService aiChatService) {
        System.out.println("AiChatController: 생성자 실행");
        this.aiChatService = aiChatService;
    }

    @GetMapping("/chat")
    public String chat(
            @RequestParam(name = "question") String question) {
                System.out.println("AiChatController: chat() - /chat 매핑함수실행");
                String chatMessage = aiChatService.chat(question);
                
                System.out.println("AiChatController:AiChatService.chat()실행 - 잼마4 ai 서버 응답 호출");
            return chatMessage;
            }
    // "/hello" 요청하면 index.html 입력양식홈페이지 리턴
    @GetMapping("/hello")
    public String hello() {
        return "index";
    }

    // 요청방법 + 요청주소 (URI : 부분주소)
    // 를 스프링 컨트롤러의 메소드와 매핑
    // 매핑함수는 스프링에 만들어져 있음
    // 요청방법 Mapping(/url) {...}
    // 웹브라우저에서 정보를 서버로 보냄
    // 서버에서 보낸정보를 추출(@RequestParam)
    @GetMapping("/greeting")
    @ResponseBody
    public String hello(
            @RequestParam(name = "name", defaultValue = "윈터") String name,
            @RequestParam(name = "age", required = false) Integer age,
            @RequestParam(name = "address", required = false) String address) {

        if (age == null) {
            return "안녕, " + name + "! 반가워.";
        }
        if (address == null) {
            return "안녕, " + name + "! "
                    + age + "살이구나.";
        }
        return "안녕, " + name + "! "
                + age + "살이구나 " + address + "살고 있구나!";
    }

    // @PathVariable : 홈페이지 URL 경로에 바뀌는 데이터가 있는 경우
    @GetMapping("/hello/{ko}/{message}")
    @ResponseBody
    public String pathHello(
            @PathVariable String ko,
            @PathVariable String message) {

        return ko + " 인사말: " + message;
    }

}
