package com.recallog.dto;

import com.recallog.entity.Post;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

// 응답 DTO: 객체 → JSON으로 바꿀 때 Jackson이 getter를 보고 JSON 필드를 만듦
// → @Getter가 없으면 응답이 {} 로 비어서 나감
@Getter
public class PostResponse {

    private final Long id;
    private final String title;
    private final String rawContent;
    private final String summarizedContent;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    // @Builder: PostResponse.builder().id(1L).title("...").build() 처럼
    // 필드 이름을 보면서 값을 넣을 수 있게 해줌 (생성자 인자 순서 헷갈릴 일이 없음)
    // private 생성자에 붙여서 밖에서는 builder()나 from()으로만 만들게 함
    @Builder
    private PostResponse(Long id, String title, String rawContent, String summarizedContent,
                         LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.rawContent = rawContent;
        this.summarizedContent = summarizedContent;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Entity → DTO 변환
    public static PostResponse from(Post post) {
        return PostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .rawContent(post.getRawContent())
                .summarizedContent(post.getSummarizedContent())
                .createdAt(post.getCreatedAt())
                .updatedAt(post.getUpdatedAt())
                .build();
    }
}