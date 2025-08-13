package org.iclass.spring_1demo.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class NewDemoService {

    @Autowired
    private NewDemoDao dao;

    public NewDemoService() {
        log.info("NewDemoService 생성자 - ");
    }

    public String greet(String name) {
        String prefix = dao.findGreetingPrefix();
        String msg = String.format("%s, %s", prefix, name);
        log.info("NewDemoService.greet -> {}", msg);
        return msg;
    }
}
