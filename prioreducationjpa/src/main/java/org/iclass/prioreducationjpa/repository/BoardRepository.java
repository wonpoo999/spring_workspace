// src/main/java/org/iclass/prioreducationjpa/repository/BoardRepository.java
package org.iclass.prioreducationjpa.repository;

import org.iclass.prioreducationjpa.domain.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board, Long> {
    Page<Board> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);
    Page<Board> findByWriterContainingIgnoreCase(String keyword, Pageable pageable);
}
