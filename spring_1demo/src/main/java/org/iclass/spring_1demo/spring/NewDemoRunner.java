package org.iclass.spring_1demo.spring;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class NewDemoRunner implements CommandLineRunner {

    private final NewDemoController controller;

    @Override
    public void run(String... args) {
        log.info("NewDemoRunner.run - start");
        String result = controller.hello("iclass");
        log.info("NewDemoRunner.run - result : {}", result);
    }
}
