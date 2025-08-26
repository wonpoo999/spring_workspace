// src/main/java/org/iclass/prioreducationjpa/web/ViewBoardController.java
package org.iclass.prioreducationjpa.web;

import lombok.RequiredArgsConstructor;
import org.iclass.prioreducationjpa.dto.BoardDtos;
import org.iclass.prioreducationjpa.dto.CommentDtos;
import org.iclass.prioreducationjpa.domain.Comment;
import org.iclass.prioreducationjpa.repository.CommentRepository;
import org.iclass.prioreducationjpa.service.BoardService;
import org.iclass.prioreducationjpa.service.CommentService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/boards")
public class ViewBoardController {
    private final BoardService boardService;
    private final CommentService commentService;
    private final CommentRepository commentRepo;

    // 목록 (검색/페이징)
    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "title") String by,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(defaultValue = "id,DESC") String sort,
                       Model model) {

        String[] ss = sort.split(",");
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(ss[1]), ss[0]));
        Page<BoardDtos.Resp> p = boardService.list(q, by, pageable);

        model.addAttribute("page", p);
        model.addAttribute("q", q);
        model.addAttribute("by", by);
        model.addAttribute("sort", sort);
        return "board/list";
    }

    // 글쓰기 폼
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("mode", "new");
        // 뷰가 단순 문자열만 쓰도록 action 고정
        model.addAttribute("action", "/boards");
        // 신규 작성 시 board 없더라도 템플릿이 안전하게 동작하지만, 명시적으로 빈 값 제공
        model.addAttribute("board", null);
        return "board/form";
    }

    // 등록
    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam String writer,
                         @RequestParam String content) {
        Long id = boardService.create(new BoardDtos.CreateReq(title, writer, content));
        return "redirect:/boards/" + id;
    }

    // 상세 (조회수 +1)
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        var board = boardService.detailAndIncrease(id);
        List<Comment> comments = commentRepo.findByBoardIdOrderByIdDesc(id);
        model.addAttribute("board", board);
        model.addAttribute("comments", comments);
        return "board/detail";
    }

    // 수정 폼
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var board = boardService.findOne(id); // 조회수 증가 없이
        model.addAttribute("board", board);
        model.addAttribute("mode", "edit");
        model.addAttribute("action", "/boards/" + id);  // PUT 대상
        return "board/form";
    }

    // 수정
    @PutMapping("/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String content) {
        boardService.update(id, new BoardDtos.UpdateReq(title, content));
        return "redirect:/boards/" + id;
    }

    // 삭제
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boardService.delete(id);
        return "redirect:/boards";
    }

    // 댓글 등록
    @PostMapping("/{boardId}/comments")
    public String createComment(@PathVariable Long boardId,
                                @RequestParam String writer,
                                @RequestParam String content) {
        commentService.create(boardId, new CommentDtos.CreateReq(writer, content));
        return "redirect:/boards/" + boardId;
    }
}
