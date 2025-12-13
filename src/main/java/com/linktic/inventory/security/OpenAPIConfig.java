package com.linktic.inventory.security;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI (Swagger) configuration for the application.
 * <p>
 * This configuration defines the global API documentation settings
 * and configures API Key authentication so that secured endpoints
 * can be tested directly from Swagger UI.
 * </p>
 *
 * The API Key is expected to be sent in the HTTP request header
 * with the name {@code X-API-KEY}.
 */
@Configuration
public class OpenAPIConfig {

    /**
     * Custom OpenAPI configuration bean.
     * <p>
     * This method:
     * <ul>
     *   <li>Defines an API Key security scheme.</li>
     *   <li>Registers the API Key as a global security requirement.</li>
     *   <li>Ensures all endpoints require the API Key unless explicitly excluded.</li>
     * </ul>
     * </p>
     *
     * @return a customized {@link OpenAPI} instance with API Key security enabled
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .components(new Components()
                        .addSecuritySchemes("api_key",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.APIKEY)
                                        .in(SecurityScheme.In.HEADER)
                                        .name("X-API-KEY")
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList("api_key"));
    }
}

