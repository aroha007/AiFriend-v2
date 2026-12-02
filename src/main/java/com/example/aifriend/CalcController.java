package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class CalcController {

    @GetMapping("/calc")
    public String calc() {
        int result = 8 / 2 * (2 + 2);
        return "8/2(2+2) = " + result;
    }

}

/* 
웹브라우저의 주소창에서 /calc 요청
calc라는 컨트롤러 하나 만듬
calc라는 요청매핑함수 만들어
8/2(2+2)를 계산해서 result라는 변수에 저장
calc 메소드는 다음의 메세지를 리턴
8/2(2+2) = " "+ result 를 리턴
 */