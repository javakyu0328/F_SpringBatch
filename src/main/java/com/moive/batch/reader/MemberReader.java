package com.moive.batch.reader;

import com.moive.batch.entity.MemberEntity;
import com.moive.batch.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Collections;

@Slf4j
@Component
@RequiredArgsConstructor //생성자 자동생성 (final 필드 DI)
public class MemberReader {

    private final MemberRepository memberRepository;

    @Bean
    public RepositoryItemReader<MemberEntity> reader() {
        RepositoryItemReader<MemberEntity> reader = new RepositoryItemReader<>();

        reader.setRepository(memberRepository); // 사용할 Repository 지정
        reader.setMethodName("findByJoinDateBefore"); // 페이징을 지원하는 메소드 지정 (Pageable 파라미터 포함)
        reader.setArguments(Collections.singletonList(LocalDate.now().minusYears(1)));  //조회 조건 : 가입일이 오늘로부터 1년 전 이전
        reader.setSort(Collections.singletonMap("id", Sort.Direction.ASC)); //조회 정렬조건(오름 차순)
        reader.setPageSize(10); // 페이지 크기 설정

        return reader;
    }
}
