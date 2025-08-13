package org.iclass.spring_1demo.old;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class DemoDao {

    public DemoDao() {
        log.info("DemoDao");
    }

    // 추가: Dao 역할 시연
    public String findGreetingPrefix() {
        log.info("DemoDao.findGreetingPrefix");
        return "Hello";
    }
}
