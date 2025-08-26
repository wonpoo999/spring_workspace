// src/main/java/org/iclass/prioreducationjpa/dto/CommentDtos.java
package org.iclass.prioreducationjpa.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CommentDtos {
    public record CreateReq(
            @NotBlank @Size(max=50)   String writer,
            @NotBlank @Size(max=1000) String content
    ) {}
    public record UpdateReq(
            @NotBlank @Size(max=1000) String content
    ) {}
    public record Resp(
            Long id, String writer, String content,
            String createdAt, String updatedAt
    ) {}
}
