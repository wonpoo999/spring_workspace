// src/main/java/org/iclass/prioreducationjpa/domain/Board.java
package org.iclass.prioreducationjpa.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "boards")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Board extends BaseTimeEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=200)
    private String title;

    @Column(nullable=false, length=50)
    private String writer;

    @Lob
    @Column(nullable=false)
    private String content;

    @Column(nullable=false)
    private long viewCount;

    @OneToMany(mappedBy="board", cascade=CascadeType.ALL, orphanRemoval=true)
    @OrderBy("id DESC")
    private List<Comment> comments = new ArrayList<>();

    public void increaseView() { this.viewCount++; }
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
