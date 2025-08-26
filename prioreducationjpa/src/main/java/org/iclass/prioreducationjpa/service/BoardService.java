// src/main/java/org/iclass/prioreducationjpa/service/BoardService.java
package org.iclass.prioreducationjpa.service;

import lombok.RequiredArgsConstructor;
import org.iclass.prioreducationjpa.domain.Board;
import org.iclass.prioreducationjpa.dto.BoardDtos;
import org.iclass.prioreducationjpa.repository.BoardRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BoardService {
    private final BoardRepository boardRepo;
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @Transactional
    public BoardDtos.Resp findOne(Long id) {                   // ✅ 추가 (조회수 증가 없이 단건 조회)
        return boardRepo.findById(id)
                .map(this::toResp)
                .orElseThrow();
    }

    @Transactional
    public Long create(BoardDtos.CreateReq req) {
        Board b = Board.builder()
                .title(req.title())
                .writer(req.writer())
                .content(req.content())
                .viewCount(0)
                .build();
        return boardRepo.save(b).getId();
    }

    public Page<BoardDtos.Resp> list(String q, String by, Pageable pageable) {
        Page<Board> page = switch (by) {
            case "writer" -> boardRepo.findByWriterContainingIgnoreCase(q, pageable);
            case "title"  -> boardRepo.findByTitleContainingIgnoreCase(q, pageable);
            default       -> boardRepo.findAll(pageable);
        };
        return page.map(this::toResp);
    }

    @Transactional
    public BoardDtos.Resp detailAndIncrease(Long id) {
        Board b = boardRepo.findById(id).orElseThrow();
        b.increaseView();
        return toResp(b);
    }

    @Transactional
    public void update(Long id, BoardDtos.UpdateReq req) {
        Board b = boardRepo.findById(id).orElseThrow();
        b.update(req.title(), req.content());
    }

    @Transactional
    public void delete(Long id) {
        boardRepo.deleteById(id);
    }

    private BoardDtos.Resp toResp(Board b) {
        return new BoardDtos.Resp(
                b.getId(), b.getTitle(), b.getWriter(), b.getContent(),
                b.getViewCount(),
                b.getCreatedAt()==null? null : b.getCreatedAt().format(F),
                b.getUpdatedAt()==null? null : b.getUpdatedAt().format(F)
        );
    }
}
