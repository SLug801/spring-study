package com.example.board.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 게시물 엔티티. CRUD(생성/조회/수정/삭제)의 주인공입니다.
 */
@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;       // 제목

    @Column(length = 2000)
    private String content;     // 내용

    private String writer;      // 작성자 닉네임 (누가 썼는지 표시용)

    private Long writerId;      // 작성자 회원 id (수정/삭제 권한 확인용)

    private LocalDateTime createdAt; // 작성 시간

    public Post() {
    }

    public Post(String title, String content, String writer, Long writerId) {
        this.title = title;
        this.content = content;
        this.writer = writer;
        this.writerId = writerId;
        this.createdAt = LocalDateTime.now();
    }

    // getter / setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getWriter() { return writer; }
    public void setWriter(String writer) { this.writer = writer; }

    public Long getWriterId() { return writerId; }
    public void setWriterId(Long writerId) { this.writerId = writerId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
