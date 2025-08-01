
#   SpringBoot Batch

##  프로젝트 소개
이 프로젝트는 **E_SpringBootBackEnd프로젝트(영화관 회원 시스템)** 에서, 가입일로부터 **1년이 지난 회원의 등급을 자동으로 업그레이드**하는 스프링 배치 프로그램입니다.  
Spring Boot + Spring Batch 기반으로 개발되었으며, **현재는 수동 실행만 가능**한 상태입니다.  
추후 스케줄링 기능(@Scheduled) 또는 외부 스케줄러(Cron, Jenkins 등)와 연동 예정입니다.
(E_SpringBootBackEnd 프로젝트 1.2V 업데이트 내용 참고)


---

##  버전  
1.0V
---

##  사용 기술

- Java 17
- Spring Boot
- Spring Batch
- Spring Data JPA
- MySQL (포트 3308)
- Gradle
- Lombok
- SLF4J

---

##  배치 Job 개요

| 항목 | 내용 |
|------|------|
| Job 이름 | `MemberGradeUpdateJob` |
| Step 구성 | 단일 Step (`MemberGradeUpdateStep`) |
| 주요 기능 | 가입일이 1년 이상 지난 회원의 등급을 "VIP"로 변경 |
| 실행 방식 | 수동 실행 (IntelliJ 또는 명령줄에서 실행) |
| 처리 방식 | Chunk 기반 처리 (`Reader → Processor → Writer`) |

---

## 주요 클래스 구조
```
batch/
├── src/main/java/com/moive/batch/
│   ├── BatchApplication.java          # 메인 실행 클래스
│   ├── config/
│   │   └── BatchConfig.java          # 배치 기본 설정
│   ├── entity/
│   │   └── MemberEntity.java         # 회원 정보 클래스
│   ├── repository/
│   │   └── MemberRepository.java     # DB 접근 인터페이스
│   ├── reader/
│   │   └── MemberReader.java         # 데이터 읽기
│   ├── processor/
│   │   └── MemberProcessor.java      #  데이터 가공
│   ├── writer/
│   │   └── MemberWriter.java         #  데이터 저장
│   └── job/
│       └── MemberGradeUpdateJobConfig.java # 배치 작업 설정
└── src/main/resources/
    └── application.yml                # 애플리케이션 설정
```

---
## 처리 로직 요약

1. **Reader**
   - 가입일이 1년 이상 지난 회원을 DB에서 조회 (`JpaPagingItemReader`)
2. **Processor**
   - 조회된 회원의 등급을 상향 조정 (C->B->A)
3. **Writer**
   - 변경된 회원 정보를 DB에 저장

---

## 향후 계획
- @Scheduled를 이용한 정기 자동 실행 구현
- 회원 등급 변경 외 기능(예: 휴면 계정 전환 등) 확장

---

## 개발자 정보  
이름: 최정규  
이메일: javakyu4030@naver.com


---

## 실행 화면 예시

1. 배치 실행 전후
![alt text](memberGradeUpdate.png)

---

## 수정 및 추가 사항
---
