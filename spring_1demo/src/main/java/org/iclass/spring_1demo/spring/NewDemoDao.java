package org.iclass.spring_1demo.spring;

import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NewDemoDao {

    public NewDemoDao() {
        log.info("NewDemoDao 생성자 - ");
    }

    public String findGreetingPrefix() {
        log.debug("NewDemoDao.findGreetingPrefix()");
        return "Hello";
    }
}
