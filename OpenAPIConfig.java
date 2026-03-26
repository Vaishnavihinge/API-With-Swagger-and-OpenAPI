package com.api.congfig;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Saree store API",
                version = "1.0",
                description = "API for managing store"
        ),servers = {
              @Server(url = "http://localhost:8080", description = "Local Server"),
              @Server(url = "http://prod.sareestore.com", description = "Production server")
        }
       )
public class OpenAPIConfig {

}
