package org.iclass.spring_7jpa.controller;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.iclass.spring_7jpa.dto.TodoDto;
import org.iclass.spring_7jpa.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
@Validated
public class APITodoController {

  private final TodoService todoService;

  // CREATE
  @PostMapping
  public ResponseEntity<TodoDto> create(@Valid @RequestBody CreateTodoRequest req) {
    TodoDto dto = TodoDto.builder()
        .title(req.title())
        .username(req.username())
        .todo_date(req.todoDate())
        .checked(Boolean.FALSE)
        .build();
    TodoDto saved = todoService.write(dto);
    return ResponseEntity.created(URI.create("/api/todos/" + saved.getId())).body(saved);
  }

  // READ - by user
  @GetMapping("/{username}")
  public ResponseEntity<List<TodoDto>> findByUser(@PathVariable String username) {
    return ResponseEntity.ok(todoService.userList(username));
  }

  // UPDATE
  @PutMapping("/{id}")
  public ResponseEntity<TodoDto> update(
      @PathVariable Long id,
      @Valid @RequestBody UpdateTodoRequest req) {
    TodoDto updated = todoService.update(id, req.title(), req.todoDate(), req.checked());
    return ResponseEntity.ok(updated);
  }

  // PATCH - toggle
  @PatchMapping("/{id}/toggle")
  public ResponseEntity<TodoDto> toggle(@PathVariable Long id) {
    return ResponseEntity.ok(todoService.toggleChecked(id));
  }

  // DELETE
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    todoService.delete(id);
    return ResponseEntity.noContent().build();
  }

  // ===== Request DTOs =====
  public record CreateTodoRequest(
      @NotBlank String title,
      @NotBlank String username,
      @NotNull LocalDate todoDate
  ) {}

  public record UpdateTodoRequest(
      @NotBlank String title,
      @NotNull LocalDate todoDate,
      @NotNull Boolean checked
  ) {}

  // ===== Error handling (간단) =====
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException e) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("BAD_REQUEST", e.getMessage()));
  }

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException e) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError("NOT_FOUND", e.getMessage()));
  }

  public record ApiError(String code, String message) {}

  // 서비스에서 사용할 간단 예외
  public static class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String msg) { super(msg); }
  }

  @GetMapping("/api/todos/{username}")
public ResponseEntity<?> getUserTodos(@PathVariable String username) {
    try {
        return ResponseEntity.ok(todoService.userList(username));
    } catch (IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
}

}
