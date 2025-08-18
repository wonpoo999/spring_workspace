package org.iclass.spring_4restapi.controller;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.iclass.spring_4restapi.dto.ProductDto;
import org.iclass.spring_4restapi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/products")
public class ProductRestController {

  private final ProductService service;

  // 검색(키워드 없으면 전체)
  @GetMapping
  public ResponseEntity<List<ProductDto>> search(@RequestParam(defaultValue = "") String keyword) {
    return ResponseEntity.ok(service.search(keyword));
  }

  // 단건 조회
  @GetMapping("/{pcode}")
  public ResponseEntity<ProductDto> get(@PathVariable String pcode) {
    ProductDto dto = service.get(pcode);
    return (dto == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(dto);
  }

  // 등록
  @PostMapping
  public ResponseEntity<?> create(@RequestBody ProductDto dto) {
    int result = service.create(dto);
    // 생성 성공 시 201 + Location 헤더
    return ResponseEntity.created(URI.create("/api/products/" + dto.getPcode()))
                         .body(Map.of("created", result));
  }

  // 수정
  @PutMapping("/{pcode}")
  public ResponseEntity<?> update(@PathVariable String pcode, @RequestBody ProductDto dto) {
    // pcode 신뢰원 통일
    if (!pcode.equals(dto.getPcode())) {
      return ResponseEntity.status(HttpStatus.BAD_REQUEST)
          .body(Map.of("error", "path pcode and body pcode mismatch"));
    }
    int result = service.update(dto);
    return ResponseEntity.ok(Map.of("updated", result));
  }

  // 삭제
  @DeleteMapping("/{pcode}")
  public ResponseEntity<?> delete(@PathVariable String pcode) {
    int result = service.delete(pcode);
    return (result == 0) ? ResponseEntity.notFound().build()
                         : ResponseEntity.noContent().build();
  }
}
