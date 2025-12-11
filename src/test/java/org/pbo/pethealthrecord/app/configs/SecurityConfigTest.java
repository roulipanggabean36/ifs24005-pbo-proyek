package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.web.SecurityFilterChain;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class SecurityConfigTest {

    @Autowired
    private SecurityFilterChain filterChain;

    @Test
    void testSecurityConfigLoads() {
        // Pastikan Bean SecurityFilterChain berhasil dibuat
        assertNotNull(filterChain);
    }
}