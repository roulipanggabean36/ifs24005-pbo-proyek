package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.Test;

class StartupInfoLoggerTests {

    @Test
    void testRun() throws Exception {
        StartupInfoLogger logger = new StartupInfoLogger();
        // Panggil method run, pastikan tidak ada exception
        logger.run("arg1"); 
    }
}