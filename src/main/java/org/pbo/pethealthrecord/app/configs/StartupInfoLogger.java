package org.pbo.pethealthrecord.app.configs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupInfoLogger implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(StartupInfoLogger.class);

    @Override
    public void run(String... args) throws Exception {
        logger.info("=================================================");
        logger.info("Aplikasi Pet Health Record Berhasil Dijalankan!");
        logger.info("Buka di browser: http://localhost:8080");
        logger.info("=================================================");
    }
}