package com.visascope.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
        // Use H2 in-memory database for tests instead of PostgreSQL
        "spring.datasource.url=jdbc:h2:mem:testdb",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop",

        // Disable the CSV data loader during tests
        // so it doesn't try to download USCIS files
        "app.data.loader.enabled=false"
})
class VisaScopeApiApplicationTests {

    @Test
    void contextLoads() {
    }

}
