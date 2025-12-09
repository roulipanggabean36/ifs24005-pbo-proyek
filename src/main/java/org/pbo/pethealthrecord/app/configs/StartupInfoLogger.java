package org.pbo.pethealthrecord.app.configs;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupInfoLogger implements ApplicationListener<ApplicationReadyEvent> {

    // INI YANG HILANG: Constructor Kosong agar Test tidak error
    public StartupInfoLogger() {
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        Environment env = event.getApplicationContext().getEnvironment();

        String port = env.getProperty("server.port", "8080");
        String contextPath = env.getProperty("server.servlet.context-path", "/");
        String address = env.getProperty("server.address", "localhost");
        
        Boolean liveReloadEnabled = env.getProperty("spring.devtools.livereload.enabled", Boolean.class, false);
        String liveReloadPort = env.getProperty("spring.devtools.livereload.port", "35729");

        System.out.println("Application started successfully!");
        System.out.println("> URL: http://" + address + ":" + port + contextPath);

        if (Boolean.TRUE.equals(liveReloadEnabled)) {
            System.out.println("> LiveReload: ENABLED (port " + liveReloadPort + ")");
        } else {
            System.out.println("> LiveReload: DISABLED");
        }
    }
}