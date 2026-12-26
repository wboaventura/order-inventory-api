package com.wboaventura.pedidos_estoque.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Order & Inventory API",
        version = "1.0",
        description = "API de pedidos e estoque com controle de concorrência"))
public class OpenApiConfig {
}
