package com.company.platform.config;



import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI icodipOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ICODIP Enterprise Backend")
                        .version("1.0.0")
                        .description("Workflow, Audit & Compliance Platform"));
    }
}

