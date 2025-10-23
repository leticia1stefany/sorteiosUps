package com.sorteasy.sorteasy.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI sorteasyOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sorteasy API")
                        .version("1.0.0")
                        .description(
                                "Documentação gerada automaticamente pelo SpringDoc OpenAPI para o projeto Sorteasy.")
                        .contact(new Contact()
                                .name("Samuel Barbosa")
                                .email("samuel@sorteasy.com")));
    }

}
