package com.linktic.inventory.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration class responsible for creating and exposing shared
 * WebClient instances within the Spring application context.
 * <p>
 * The WebClient bean provided here can be injected into services or
 * components that need to perform HTTP calls to external microservices
 * or APIs.
 */
@Configuration
public class WebClientConfig {

    /**
     * Creates and configures a default {@link WebClient} instance.
     * <p>
     * This WebClient can be reused across the application to perform
     * synchronous or asynchronous HTTP requests.
     *
     * @return a preconfigured WebClient instance
     */
    @Bean
    public WebClient webClient() {
        return WebClient.builder().build();
    }
}
