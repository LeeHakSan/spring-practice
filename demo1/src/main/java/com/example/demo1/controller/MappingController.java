package com.example.demo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// URL 매핑하는 기법
@Controller // IoC (inversion of controller) 제어의 역전 (주객전도)
// 실행의 제어권을 개발자에게서 프레임 워크로 넘겼다
public class MappingController {

    // 응답시에 html 파일로 응답하는 방법
    // 주소 설계 : http://localhost:8080/home-page
    @GetMapping("/home-page")
    public String homepage(Model model) {

        model.addAttribute("name", "홍길동");
        // 확장자 생략 가능
        // spring은 @Controller의 어노테이션 기본 동작은 return 타입이 String 일 때 먼저
        // 템플릿 파일을 찾도록 기본값이 정해져 있다

        return "index";
    }

    // 주소 설계 : http://localhost:8080/home-page2
    @GetMapping("/home-page2")
    public String homepage2() {
        // 확장자 생략 가능
        // spring은 @Controller의 어노테이션 기본 동작은 return 타입이 String 일 때 먼저
        // 템플릿 파일을 찾도록 기본값이 정해져 있다

        return "index2";
    }


}
