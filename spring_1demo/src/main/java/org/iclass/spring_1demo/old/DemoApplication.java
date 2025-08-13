package org.iclass.spring_1demo.old;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

        // old 방식: 직접 new로 체인 연결 + 로그 확인
        DemoController controller = new DemoController();
        log.info("Application main - controller : {} ", controller.getClass().toString());

        String result = controller.hello("iclass");
        log.info("Application main - result : {}", result);
    }
}
