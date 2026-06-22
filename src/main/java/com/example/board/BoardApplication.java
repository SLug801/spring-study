package com.example.board;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 프로그램의 시작점(main).
 * 이 클래스를 실행하면 내장 톰캣 서버가 켜지고 http://localhost:8080 에서 접속할 수 있습니다.
 *
 * @SpringBootApplication 안에는 3가지가 들어있습니다:
 *  - @Configuration : 설정 클래스
 *  - @EnableAutoConfiguration : 스프링이 알아서 필요한 설정을 자동으로 해줌
 *  - @ComponentScan : 이 패키지 하위의 @Controller, @Service 등을 스캔해서 등록
 */
@SpringBootApplication
public class BoardApplication {

    public static void main(String[] args) {
        SpringApplication.run(BoardApplication.class, args);
    }
}
