package org.iclass.spring_4restapi.controller;

import java.util.List;
import java.util.Map;

import org.iclass.spring_4restapi.dto.CustomerDto;
import org.iclass.spring_4restapi.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Slf4j
@RequiredArgsConstructor // final 필드만 초기화 생성자 생성 → DI
@RestController
public class CustomerRestController {

  private final CustomerService service;

  @GetMapping("/api/customers")
  public ResponseEntity<List<CustomerDto>> getCustomers() {
    return ResponseEntity.ok(service.allCustomers());
  }

  @GetMapping("/api/customers/{customerid}")
  public ResponseEntity<CustomerDto> getCustomer(@PathVariable String customerid) {
    return ResponseEntity.ok(service.getCustomer(customerid));
  }

  @PostMapping("/api/customers")
  public ResponseEntity<?> save(@RequestBody CustomerDto dto) {
    // @RequestBody : 요청의 본문 json 문자열을 자바 CustomerDto 타입 객체로 변환
    // ㄴ 여러개의 값을 dto 타입으로 받을 때 필요.
    // insert 는 db에서 무결성 위반 등 오류 발생 가능성 있음.
    try {
      int result = service.join(dto);
      return ResponseEntity.status(HttpStatus.CREATED)
                           .body(Map.of("success", result));
    } catch (Exception e) {
      log.info("save 예외 : {}", e.getMessage());
      return ResponseEntity.badRequest()
                           .body(Map.of("error", e.getMessage()));
    }
  }

}
