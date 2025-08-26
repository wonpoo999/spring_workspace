// src/main/java/org/iclass/spring_7jpa/controller/RootController.java
package org.iclass.spring_7jpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {
  @GetMapping("/")
  public String home() {
    return "redirect:/api/todos/iclass"; // 혹은 문서 페이지로
  }
}
