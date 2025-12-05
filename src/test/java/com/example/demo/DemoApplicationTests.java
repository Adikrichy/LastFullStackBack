package com.example.demo;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.demo.controller.CarController;
import com.example.demo.controller.OwnerController;

@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private CarController carController;

    @Autowired
    private OwnerController ownerController;

    @Test
    void contextLoads() {
        assertThat(carController).isNotNull();
        assertThat(ownerController).isNotNull();
    }
}
