// src/main/java/org/iclass/prioreducationjpa/service/CommentService.java
package org.iclass.prioreducationjpa.service;

import lombok.RequiredArgsConstructor;
import org.iclass.prioreducationjpa.domain.Board;
import org.iclass.prioreducationjpa.domain.Comment;
import org.iclass.prioreducationjpa.dto.CommentDtos;
import org.iclass.prioreducationjpa.repository.BoardRepository;
import org.iclass.prioreducationjpa.repository.CommentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentService {
    private final BoardRepository boardRepo;
    private final CommentRepository commentRepo;
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Transactional
    public Long create(Long boardId, CommentDtos.CreateReq req) {
        Board b = boardRepo.findById(boardId).orElseThrow();
        Comment c = Comment.builder()
                .writer(req.writer())
                .content(req.content())
                .board(b)
                .build();
        return commentRepo.save(c).getId();
    }

    @Transactional
    public void update(Long id, CommentDtos.UpdateReq req) {
        Comment c = commentRepo.findById(id).orElseThrow();
        c.update(req.content());
    }

    @Transactional
    public void delete(Long id) {
        commentRepo.deleteById(id);
    }
}
