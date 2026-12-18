package com.recallog.service;

import com.recallog.dto.PostCreateRequest;
import com.recallog.dto.PostResponse;
import com.recallog.entity.Post;
import com.recallog.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public PostResponse create(PostCreateRequest request){
        Post post = new Post(request.getTitle(), request.getRawContent());
        Post saved = postRepository.save(post);

        //TODO: AI로 정리해서 saved.updateSummary(...)
        return PostResponse.from(saved);

    }

    public List<PostResponse> findAll(){
        return postRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(PostResponse::from)
                .toList();
    }

    public PostResponse findById(Long id) {
        return PostResponse.from(getPost(id));
    }

    // soft delete: DELETE 쿼리가 아니라 deleted_at에 시간을 넣는 UPDATE 쿼리가 나감
    @Transactional
    public void delete(Long id) {
        Post post = getPost(id);
        post.softDelete();
        // save()를 안 불러도 됨!
        // 트랜잭션 안에서 조회한 엔티티의 값을 바꾸면, 트랜잭션이 끝날 때 JPA가 변경을 감지해서
        // 자동으로 UPDATE 쿼리를 보냄. 이걸 "변경 감지(dirty checking)"라고 함
    }

    // 여러 메서드에서 쓰는 "없으면 예외" 로직을 private 메서드로 뺌
    private Post getPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시물이 없습니다. id=" + id));
    }
}
