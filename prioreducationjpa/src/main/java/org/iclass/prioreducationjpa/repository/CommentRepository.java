// src/main/java/org/iclass/prioreducationjpa/repository/CommentRepository.java
package org.iclass.prioreducationjpa.repository;

import org.iclass.prioreducationjpa.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByBoardIdOrderByIdDesc(Long boardId);   // ✅ 추가
}
