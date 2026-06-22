package com.example.board.web;

import com.example.board.domain.Member;
import com.example.board.domain.Post;
import com.example.board.repository.PostRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 게시판 CRUD 컨트롤러.
 *
 *  목록 보기   GET  /posts
 *  글쓰기 폼   GET  /posts/new
 *  글 등록     POST /posts        (Create)
 *  상세 보기   GET  /posts/{id}    (Read)
 *  수정 폼     GET  /posts/{id}/edit
 *  글 수정     POST /posts/{id}/edit (Update)
 *  글 삭제     POST /posts/{id}/delete (Delete)
 */
@Controller
@RequestMapping("/posts") // 이 컨트롤러의 모든 주소는 /posts 로 시작
public class PostController {

    private final PostRepository postRepository;

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // ===== 목록 (Read 전체) =====
    @GetMapping
    public String list(Model model, HttpSession session) {
        // 최신순으로 모든 글을 가져와 화면에 전달
        model.addAttribute("posts", postRepository.findAllByOrderByIdDesc());
        // 로그인 상태인지 화면에서 쓰기 위해 로그인 회원 정보도 같이 전달
        model.addAttribute("loginMember", getLoginMember(session));
        return "posts/list";
    }

    // ===== 글쓰기 폼 =====
    @GetMapping("/new")
    public String writeForm(HttpSession session) {
        // 로그인하지 않았으면 로그인 화면으로 보냄
        if (getLoginMember(session) == null) {
            return "redirect:/login";
        }
        return "posts/write";
    }

    // ===== 글 등록 (Create) =====
    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam String content,
                         HttpSession session) {

        Member loginMember = getLoginMember(session);
        if (loginMember == null) {
            return "redirect:/login";
        }

        // 새 게시물을 만들어 저장(INSERT)
        Post post = new Post(title, content, loginMember.getNickname(), loginMember.getId());
        postRepository.save(post);

        return "redirect:/posts";
    }

    // ===== 상세 보기 (Read 하나) =====
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, HttpSession session) {
        // id로 글 1개 조회. 없으면 목록으로 돌려보냄
        Post post = postRepository.findById(id).orElse(null);
        if (post == null) {
            return "redirect:/posts";
        }
        model.addAttribute("post", post);
        model.addAttribute("loginMember", getLoginMember(session));
        return "posts/detail";
    }

    // ===== 수정 폼 =====
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, HttpSession session) {
        Post post = postRepository.findById(id).orElse(null);
        if (post == null) {
            return "redirect:/posts";
        }
        // 본인이 쓴 글만 수정 가능
        if (!isWriter(post, session)) {
            return "redirect:/posts/" + id;
        }
        model.addAttribute("post", post);
        return "posts/edit";
    }

    // ===== 글 수정 (Update) =====
    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String content,
                         HttpSession session) {

        Post post = postRepository.findById(id).orElse(null);
        if (post == null) {
            return "redirect:/posts";
        }
        if (!isWriter(post, session)) {
            return "redirect:/posts/" + id;
        }

        // 값을 바꾸고 다시 save 하면 UPDATE 됩니다.
        post.setTitle(title);
        post.setContent(content);
        postRepository.save(post);

        return "redirect:/posts/" + id;
    }

    // ===== 글 삭제 (Delete) =====
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, HttpSession session) {
        Post post = postRepository.findById(id).orElse(null);
        if (post != null && isWriter(post, session)) {
            postRepository.delete(post); // DELETE
        }
        return "redirect:/posts";
    }

    // ===== 아래는 중복 코드를 줄이기 위한 도우미(private) 메서드들 =====

    /** 세션에서 로그인한 회원을 꺼낸다. 로그인 안 했으면 null */
    private Member getLoginMember(HttpSession session) {
        return (Member) session.getAttribute(SessionConst.LOGIN_MEMBER);
    }

    /** 지금 로그인한 사람이 이 글의 작성자인지 확인 */
    private boolean isWriter(Post post, HttpSession session) {
        Member loginMember = getLoginMember(session);
        return loginMember != null && loginMember.getId().equals(post.getWriterId());
    }
}
