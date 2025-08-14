package org.iclass.spring_2di.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class CustomerService {
  private CustomerDao dao;

  @Autowired  // Autowired 없으면 안 찾아와서 null 처리 되어 여기서 부터 막히고 그 밑에건 실행도 안 된단다아아아아
  public void setDao(CustomerDao dao) {
    this.dao = dao;
  }

  public void test() {
    log.info("CustomerService test - dao : {}", this.dao.getClass().toString());
    dao.setGroups();
  }
}