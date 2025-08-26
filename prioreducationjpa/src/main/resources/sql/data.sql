-- src/main/resources/data.sql
INSERT INTO boards(id, title, writer, content, view_count, created_at, updated_at)
VALUES (1, '첫 글입니다', '노준', 'JPA 게시판 시작!', 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO comments(id, writer, content, board_id, created_at, updated_at)
VALUES (1, '웰컴봇', '축하합니다 🎉', 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
