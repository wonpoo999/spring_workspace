// src/main/java/org/iclass/prioreducationjpa/dto/BoardDtos.java
package org.iclass.prioreducationjpa.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class BoardDtos {
    public record CreateReq(
            @NotBlank @Size(max=200) String title,
            @NotBlank @Size(max=50)  String writer,
            @NotBlank                String content
    ) {}
    public record UpdateReq(
            @NotBlank @Size(max=200) String title,
            @NotBlank                String content
    ) {}
    public record Resp(
            Long id, String title, String writer, String content,
            long viewCount, String createdAt, String updatedAt
    ) {}
}
