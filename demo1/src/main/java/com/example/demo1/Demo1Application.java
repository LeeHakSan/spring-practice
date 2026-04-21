package com.example.demo1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Demo1Application {

	// 메인 함수가 실행 되면 내장 되어 있는 톰캣 서버도 같이 실행됨
	public static void main(String[] args) {
		SpringApplication.run(Demo1Application.class, args);
	}

}
