package com.recallog.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
// 이 엔티티를 조회하는 모든 쿼리에 WHERE deleted_at IS NULL 을 자동으로 붙여줌
// → 삭제된 글은 findAll, findById 어디서도 안 보임
@SQLRestriction("deleted_at IS NULL")
// extends BaseTimeEntity: createdAt, updatedAt, deletedAt 컬럼을 물려받음
public class Post extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    // 긴 글이라 기본 varchar(255) 대신 TEXT 타입으로
    @Column(nullable = false, columnDefinition = "TEXT")
    private String rawContent;

    // AI 정리 결과. 2단계에서 채움
    @Column(columnDefinition = "TEXT")
    private String summarizedContent;

    public Post(String title, String rawContent) {
        this.title = title;
        this.rawContent = rawContent;
    }

    public void updateSummary(String summarizedContent) {
        this.summarizedContent = summarizedContent;
    }
}