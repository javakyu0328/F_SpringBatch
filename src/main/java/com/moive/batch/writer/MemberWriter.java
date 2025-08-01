package com.moive.batch.writer;

import com.moive.batch.entity.MemberEntity;
import com.moive.batch.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
//가공한 데이터를 DB에 저장하는 역할
public class MemberWriter implements ItemWriter<MemberEntity> {

    private final MemberRepository memberRepository;

    @Override
    public void write(Chunk<? extends MemberEntity> members) throws Exception{

        log.info("Writing {} members to database", members.size());
        
        //변경된 회원 리스트를 한꺼번에 저장
        memberRepository.saveAll(members);
        
        log.info("Successfully saved {} members", members.size());
    }
}
