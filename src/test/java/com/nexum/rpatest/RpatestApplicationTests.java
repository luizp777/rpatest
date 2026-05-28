package com.nexum.rpatest;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class RpatestApplicationTests {

    @MockitoBean
    private RpaOrchestrator rpaOrchestrator;

    @Test
    void contextLoads() {
    }

}
