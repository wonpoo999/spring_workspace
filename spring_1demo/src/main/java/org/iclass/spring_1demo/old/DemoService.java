package org.iclass.spring_1demo.old;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DemoService {
    private DemoDao dao;

    public DemoService() {
        this.dao = new DemoDao(); // 객체를 직접 생성하여 할당
        log.info("DemoService");
    }

    // 추가: Service 역할 시연
    public String greet(String name) {
        String prefix = dao.findGreetingPrefix();
        String msg = String.format("%s, %s", prefix, name);
        log.info("DemoService.greet -> {}", msg);
        return msg;
    }
}
