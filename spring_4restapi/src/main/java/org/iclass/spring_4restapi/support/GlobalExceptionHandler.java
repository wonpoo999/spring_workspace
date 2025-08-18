package org.iclass.spring_4restapi.support;

import java.util.*;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

  // @Valid(@RequestBody) 실패
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, Object>> handleInvalidBody(MethodArgumentNotValidException ex) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("error", "validation_failed");
    List<Map<String, String>> fields = new ArrayList<>();
    ex.getBindingResult().getFieldErrors().forEach(err -> {
      fields.add(Map.of("field", err.getField(), "message", err.getDefaultMessage()));
    });
    body.put("fields", fields);
    return ResponseEntity.badRequest().body(body);
  }

  // @PathVariable / @RequestParam 제약 실패(@Validated)
  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<Map<String, Object>> handleConstraint(ConstraintViolationException ex) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("error", "constraint_violation");
    List<Map<String, String>> fields = new ArrayList<>();
    ex.getConstraintViolations().forEach(cv -> {
      String path = cv.getPropertyPath().toString(); // method.param
      String field = path.contains(".") ? path.substring(path.lastIndexOf('.') + 1) : path;
      fields.add(Map.of("field", field, "message", cv.getMessage()));
    });
    body.put("fields", fields);
    return ResponseEntity.badRequest().body(body);
  }

  // DB 무결성(중복키 등)
  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<Map<String, String>> handleIntegrity(DataIntegrityViolationException ex) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(Map.of("error", "data_integrity_violation",
                     "message", Optional.ofNullable(ex.getMostSpecificCause())
                                        .map(Throwable::getMessage).orElse(ex.getMessage())));
  }
}
