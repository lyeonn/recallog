package com.recallog.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

// 요청 DTO: 프론트가 보낸 JSON을 받는 용도
@Getter
// JSON → 객체로 바꿀 때 Jackson(JSON 라이브러리)이
// 1) 기본 생성자로 빈 객체를 만들고 2) 필드에 값을 채워 넣음 → 그래서 기본 생성자가 꼭 필요함
// protected: Jackson은 쓸 수 있지만 우리 코드에서 아무 데서나 new 하지는 못하게
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PostCreateRequest {

    @NotBlank(message = "제목을 입력해 주세요.")
    private String title;

    @NotBlank(message = "공부한 내용을 입력해 주세요.")
    private String rawContent;

    // @Setter는 일부러 안 붙임
    // setter가 없어도 Jackson은 getter가 있는 private 필드에 값을 넣을 수 있음
}