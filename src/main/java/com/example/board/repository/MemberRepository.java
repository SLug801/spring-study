package com.example.board.repository;

import com.example.board.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * JpaRepository를 상속하면 save(저장), findById(조회), findAll, delete 등
 * 기본 CRUD 메서드를 자동으로 사용할 수 있습니다. (직접 구현 안 해도 됨)
 *
 * JpaRepository<엔티티타입, PK타입>
 */
public interface MemberRepository extends JpaRepository<Member, Long> {

    // 메서드 이름 규칙만 지키면 JPA가 알아서 쿼리를 만들어 줍니다.
    // findByLoginId -> "loginId 컬럼이 일치하는 회원을 찾아라"
    // Optional: 결과가 없을 수도 있음을 표현
    Optional<Member> findByLoginId(String loginId);

    boolean existsByLoginId(String loginId); // 아이디 중복 체크용
}
