package com.moive.batch.job;

import com.moive.batch.entity.MemberEntity;
import com.moive.batch.processor.MemberProcessor;
import com.moive.batch.reader.MemberReader;
import com.moive.batch.writer.MemberWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.time.LocalDateTime;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class MemberGradeUpdateJobConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final MemberReader memberReader;
    private final MemberProcessor memberProcessor;
    private final MemberWriter memberWriter;

    // 배치 Job 정의: 회원 등급 업데이트 작업 단위
    @Bean
    public Job memberGradeUpdateJob() {
        log.info("Creating memberGradeUpdateJob bean");
        return new JobBuilder("memberGradeUpdateJob", jobRepository)
                .start(memberGradeUpdateStep())
                .incrementer(new RunIdIncrementer()) // 매번 새로운 Job Instance 생성
                .build();
    }

    // Step 정의: Reader → Processor → Writer 순서로 처리하는 한 단위 작업
    @Bean
    public Step memberGradeUpdateStep() {
        log.info("Creating memberGradeUpdateStep bean");
        return new StepBuilder("memberGradeUpdateStep", jobRepository)
                .<MemberEntity, MemberEntity>chunk(10, transactionManager)
                .reader(memberReader.reader())
                .processor(memberProcessor)
                .writer(memberWriter)
                .build();
    }

    // 자동 실행 대신 수동 실행으로 변경하여 매번 새로운 파라미터로 실행
    @Bean
    public ApplicationRunner jobRunner(JobLauncher jobLauncher, Job memberGradeUpdateJob) {
        return args -> {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addString("timestamp", LocalDateTime.now().toString())
                    .toJobParameters();
            
            log.info("Starting job with parameters: {}", jobParameters);
            jobLauncher.run(memberGradeUpdateJob, jobParameters);
        };
    }
}
