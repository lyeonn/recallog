package com.recallog.repository;

import com.recallog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    //createdAt이 부모 클래스에 있어도 메서드 이름 쿼리는 그대로 동작한다
    List<Post> findAllByOrderByCreatedAtDesc();
}

