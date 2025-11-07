package com.soydz.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Flight",
                version = "0.0.1",
                description = "Gestión de vuelos"
        )
)
@Configuration
public class SwaggerConfig {
}
