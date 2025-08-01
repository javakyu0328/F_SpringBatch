package com.moive.batch.repository;

import com.moive.batch.entity.MemberEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, String> {

    // 가입일이 'before'날짜보다 이전인 회원 조회
    List<MemberEntity> findByJoinDateBefore(LocalDate before);
    
    // RepositoryItemReader를 위한 페이징 메소드
    Page<MemberEntity> findByJoinDateBefore(LocalDate before, Pageable pageable);
}
