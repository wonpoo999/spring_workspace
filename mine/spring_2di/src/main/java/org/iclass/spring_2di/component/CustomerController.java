package org.iclass.spring_2di.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class CustomerController {
  private CustomerService service;

  @Autowired   // setter를 직접 코딩해서 실행하지 않아도 @Autowired 로 자동 주입 실행이 된다..
  public void setService(CustomerService service) { // setService 이외에 makeService 등등 다른이름도 OK!
    // 인자의 타입이 중요. 인자 타입의 bean 을 가져와서 대입문 실행. => setter 로 의존관계 주입
            // method 이름은 setService 이외에 makeService 요런식으로 등등 다른 이름이어도 상관없다. 
        // 다만, 이름이 중요한 것이 아니라 인자의 타입이 중요하다 이 말이다.   
        // 인자 타입의 bean을 가져와서 대입문 실행하는겨.     
    this.service = service;
  }

  public void test() {
    log.info("CustomerController test - service : ", this.service.getClass().toString());
  }
}