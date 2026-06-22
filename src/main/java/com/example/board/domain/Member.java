package com.example.board.domain;

import jakarta.persistence.*;

/**
 * 회원(사용자) 정보를 담는 엔티티.
 * @Entity 가 붙으면 JPA가 이 클래스를 DB 테이블과 연결해줍니다.
 * 클래스 = 테이블, 필드 = 컬럼, 객체 1개 = 행(row) 1개 라고 생각하면 됩니다.
 */
@Entity
public class Member {

    @Id // 기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 1,2,3... DB가 자동으로 번호 매김
    private Long id;

    @Column(unique = true) // 같은 아이디 중복 가입 방지
    private String loginId;   // 로그인용 아이디

    private String password;  // 비밀번호 (학습용이라 평문 저장. 실제 서비스라면 암호화해야 함!)

    private String nickname;  // 화면에 보여줄 이름

    // JPA는 기본 생성자가 필요합니다.
    public Member() {
    }

    public Member(String loginId, String password, String nickname) {
        this.loginId = loginId;
        this.password = password;
        this.nickname = nickname;
    }

    // getter / setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLoginId() { return loginId; }
    public void setLoginId(String loginId) { this.loginId = loginId; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
}
