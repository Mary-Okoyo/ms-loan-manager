package com.pezesha.loanmanager.config;


import org.h2.tools.Server;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import java.sql.SQLException;

@Configuration
public class H2ConsoleConfig {

    private final String webPort = "8081";
    private Server webServer;

    @EventListener(ApplicationStartedEvent.class)
    public void start() throws SQLException {
        this.webServer = Server.createWebServer("-webPort", webPort).start();
    }

    @EventListener(ContextClosedEvent.class)
    public void stop() throws SQLException {
        this.webServer.stop();
    }
}
