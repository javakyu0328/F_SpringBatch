package com.moive.batch.processor;

import com.moive.batch.entity.MemberEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MemberProcessor implements ItemProcessor<MemberEntity, MemberEntity> {

    public MemberEntity process(MemberEntity member) throws Exception{

        String oldGrade = member.getGrade();
        String newGrade = oldGrade;

        // 현재 등급에 따라 순차적으로 업그레이드 진행
        switch (oldGrade){
            case "C":
                newGrade = "B";
                member.setGrade("B");
                break;
            case "B":
                newGrade = "A";
                member.setGrade("A");
                break;
            default:
                break;
        }

        log.info("Processing member: ID={}, Name={}, Grade: {} -> {}", 
                member.getId(), member.getName(), oldGrade, newGrade);

        return member;  //변경된 entity를 반환 -> 다음 writer에 전달
    }
}
