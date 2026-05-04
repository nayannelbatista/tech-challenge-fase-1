package com.restaurantes.sistema;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de gestão de restaurantes")
                        .version("1.0")
                        .description("API para cadastro e gestão de usuários do sistema de restaurantes"));
    }
}
