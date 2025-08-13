package org.iclass.spring_1demo.spring;

import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

@Component
@Slf4j
public class NewDemoController {
    private NewDemoService service;

    public NewDemoController() {
        log.info("NewDemoController 생성자 - ");
    }

    @Autowired
    public void setService(NewDemoService service) {
        this.service = service;
        log.info("NewDemoController.setService - service : {}", service.getClass().toString());
    }

    public String hello(String name) {
        log.info("NewDemoController.hello - name : {}", name);
        return service.greet(name);
    }
}
