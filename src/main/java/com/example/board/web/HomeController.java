package com.example.board.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * 첫 화면(/)으로 오면 게시판 목록으로 보냅니다.
     * "redirect:" 를 붙이면 해당 주소로 다시 이동(redirect)합니다.
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/posts";
    }
}
