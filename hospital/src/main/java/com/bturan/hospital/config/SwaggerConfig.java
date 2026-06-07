package com.bturan.hospital.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.OAuthFlow;
import io.swagger.v3.oas.models.security.OAuthFlows;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hastane Yönetim Sistemi API")
                        .description("Hastane, Departman, Doktor, Hasta, Randevu, Reçete ve İlaç yönetimi")
                        .version("v1")
                        .contact(new Contact()
                                .name("Hospital API")
                                .email("info@hospital.com")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080/api")
                                .description("Local")))
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth")
                        .addList("oauth2"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .name("bearerAuth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT token'ı buraya yapıştır"))
                        .addSecuritySchemes("oauth2",
                                new SecurityScheme()
                                        .name("oauth2")
                                        .type(SecurityScheme.Type.OAUTH2)
                                        .flows(new OAuthFlows()
                                                .password(new OAuthFlow()
                                                        .tokenUrl("http://localhost:8180/realms/hospital/protocol/openid-connect/token")
                                                        .refreshUrl("http://localhost:8180/realms/hospital/protocol/openid-connect/token")))));
    }
}
