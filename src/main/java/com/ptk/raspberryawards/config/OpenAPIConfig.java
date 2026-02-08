package com.ptk.raspberryawards.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    private static final String API_DESCRIPTION = "API para consulta de indicados e vencedores do Golden Raspberry " +
            "Awards";

    private static final String API_TITLE = "Golden Raspberry Awards API";
    private static final String API_VERSION = "1.0";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(
                new Info()
                    .description(API_DESCRIPTION)
                    .title(API_TITLE)
                    .version(API_VERSION)
            );
    }
}
