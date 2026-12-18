package com.recallog.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

// @MappedSuperclass: 테이블로 만들어지지 않고, 상속받는 엔티티에 필드(컬럼)만 물려줌
@MappedSuperclass
// 엔티티가 저장·수정될 때 AuditingEntityListener가 끼어들어서 아래 시간 필드를 채워줌
@EntityListeners(AuditingEntityListener.class)
@Getter
// abstract: 이 클래스 혼자서는 new로 만들 일이 없으니까
public abstract class BaseTimeEntity {

    // 처음 저장(INSERT)될 때 자동으로 현재 시간
    // updatable = false: 한 번 들어가면 UPDATE 때 바뀌지 않게
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 저장될 때, 그리고 값이 바뀌어 UPDATE될 때마다 자동으로 현재 시간
    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // soft delete용. 자동으로 채워지지 않고 softDelete()를 불러야 들어감
    // null이면 살아있는 데이터, 값이 있으면 삭제된 데이터
    private LocalDateTime deletedAt;

    public void softDelete() {
        this.deletedAt = LocalDateTime.now();
    }

    public boolean isDeleted() {
        return deletedAt != null;
    }
}