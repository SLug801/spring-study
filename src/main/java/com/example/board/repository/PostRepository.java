package com.example.board.repository;

import com.example.board.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // 최신 글이 위로 오도록 id 내림차순 정렬해서 전체 조회
    List<Post> findAllByOrderByIdDesc();
}
