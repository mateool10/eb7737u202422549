package com.electromove.charging.platform.u202422549.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI configuration for the ElectroMove Charging Platform documentation.
 *
 * @author Jorge Mateo León Naupari
 */
@Configuration
public class OpenApiConfiguration {

    @Value("${documentation.application.description}")
    private String applicationDescription;

    @Value("${documentation.application.version}")
    private String applicationVersion;

    /**
     * Creates the OpenAPI definition with the application information and the local server.
     *
     * @return the {@link OpenAPI} definition
     */
    @Bean
    public OpenAPI electroMoveChargingPlatformOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("ElectroMove Charging Platform API")
                        .description(applicationDescription)
                        .version(applicationVersion)
                        .contact(new Contact()
                                .name("Jorge Mateo León Naupari")
                                .url("https://github.com/mateool10"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Local server")));
    }
}
