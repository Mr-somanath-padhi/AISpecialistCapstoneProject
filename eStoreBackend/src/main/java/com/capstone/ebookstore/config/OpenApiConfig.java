package com.capstone.ebookstore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenApi() {

        return new OpenAPI()

                .info(

                        new Info()

                                .title(
                                        "EBookStore API"
                                )

                                .version(
                                        "1.0"
                                )

                                .description(
                                        "Capstone Project API"
                                )
                );
    }
}