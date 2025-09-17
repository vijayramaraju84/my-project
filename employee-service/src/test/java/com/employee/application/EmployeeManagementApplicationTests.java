package com.employee.application;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")  // <- Use H2 profile
class EmployeeManagementApplicationTests {

    @Test
    void contextLoads() {
    }
}
