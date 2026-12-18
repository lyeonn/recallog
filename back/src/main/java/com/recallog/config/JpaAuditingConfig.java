package com.recallog.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

// JPA Auditing(생성·수정 시간 자동 기록) 기능을 켜는 설정
// 메인 클래스(RecallogApplication)에 붙여도 되지만, 따로 빼두면
// 나중에 @WebMvcTest 같은 슬라이스 테스트에서 JPA 관련 에러가 안 남
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
}