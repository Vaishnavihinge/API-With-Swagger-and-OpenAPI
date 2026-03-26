package com.api.congfig;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerGroupingConfig {

    @Bean
    public GroupedOpenApi publicApi(){
        return GroupedOpenApi.builder()
                .group("PUBLIC")
                .pathsToMatch("/api/sarees/**")
                .build();
    }

    public GroupedOpenApi adminApi(){
        return GroupedOpenApi.builder()
                .group("ADMIN")
                .pathsToMatch("/api/admin/**")
                .build();
    }
}
