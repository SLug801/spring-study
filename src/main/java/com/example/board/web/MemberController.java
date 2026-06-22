package com.example.board.web;

import com.example.board.domain.Member;
import com.example.board.repository.MemberRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * 회원가입 / 로그인 / 로그아웃을 담당하는 컨트롤러.
 *
 * 컨트롤러는 요청(URL)을 받아서 -> 로직을 처리하고 -> 보여줄 화면 이름을 돌려줍니다.
 *  - @GetMapping : 주소창으로 들어오는 "조회" 요청 (화면 보여주기)
 *  - @PostMapping : 폼(form) 제출 같은 "처리" 요청 (데이터 보내기)
 */
@Controller
public class MemberController {

    private final MemberRepository memberRepository;

    // 스프링이 MemberRepository 구현체를 자동으로 넣어줍니다(의존성 주입, DI).
    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // ===== 회원가입 =====

    @GetMapping("/signup")
    public String signupForm() {
        return "signup"; // templates/signup.html 을 보여줌
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String loginId,
                         @RequestParam String password,
                         @RequestParam String nickname,
                         Model model) {

        // 아이디 중복 체크
        if (memberRepository.existsByLoginId(loginId)) {
            model.addAttribute("error", "이미 사용 중인 아이디입니다.");
            return "signup";
        }

        // 새 회원을 만들어 저장(=INSERT)
        memberRepository.save(new Member(loginId, password, nickname));

        // 가입 후 로그인 화면으로 이동
        return "redirect:/login";
    }

    // ===== 로그인 =====

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String loginId,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        // 아이디로 회원을 찾는다
        Optional<Member> found = memberRepository.findByLoginId(loginId);

        // 회원이 없거나 비밀번호가 다르면 로그인 실패
        if (found.isEmpty() || !found.get().getPassword().equals(password)) {
            model.addAttribute("error", "아이디 또는 비밀번호가 올바르지 않습니다.");
            return "login";
        }

        // 로그인 성공! 세션에 로그인한 회원을 저장해두면
        // 이후 요청에서 "이 사람은 로그인 상태"임을 알 수 있습니다.
        session.setAttribute(SessionConst.LOGIN_MEMBER, found.get());

        return "redirect:/posts";
    }

    // ===== 로그아웃 =====

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        // 세션을 통째로 비우면 로그아웃됩니다.
        session.invalidate();
        return "redirect:/posts";
    }
}
