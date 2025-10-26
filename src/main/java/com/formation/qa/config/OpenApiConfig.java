package com.formation.qa.config;

import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public GroupedOpenApi publicApi(){
        return GroupedOpenApi.builder()
                .group("qa")
                .packagesToScan("com.formation.qa.web")
                .addOpenApiCustomizer(openApi -> openApi.setInfo(new Info().title("Mini QA API").version("v1")))
                .build();
    }
}
