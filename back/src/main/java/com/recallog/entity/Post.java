package com.recallog.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
//이 클래스가 DB 테이블과 연결된다는 표시

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//JPA는 기본 생성자가 필수. 대신 외부에서 new Post()로 빈 객체 못만들게 protected로 막음
public class Post {

    @Id //기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
