package com.example.demo1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// @Controller
@RestController // @Controller + ResponseBody
public class MappingRestController {

    // http://localhost:8080/hi
    @GetMapping("/hi")
    // @ResponseBody // 템플릿 파일을 찾는 게 아니라 데이터 반환이다
    public String hi() {
        // 템플릿 파일을 찾아주는 이름은 viewReserve
        return "안녕반가워";
    }

    @GetMapping("/hi2")
    public String hi2() {
        return "{\"name\" : \"홍길동\", \"age\" :  10};";
    }

    // 경로변수 (pathVariable)
    // 주소 설계 : http://localhost:8080/users/{userId} --> {userId} 사용자 입력값
    // http://localhost:8080/users/101
    @GetMapping("users/{userId}")
    public String findUser(@PathVariable(name = "userId") Integer b) {
        return b + " <-- 값 확인";
    }

    // 쿼리 파라미터 (RequestParam)
    // 주소 설계 : http://localhost:8080/search?keyword="타이틀1"&page=1
    @GetMapping("/search")
    public String search(@RequestParam(name = "keyword") String keyword,
                         @RequestParam(name = "page") Integer page) {
        System.out.println("keyword : " + keyword);
        System.out.println("page : " + page);
        return "[" + keyword + " : " + page + "]";

    }


}
