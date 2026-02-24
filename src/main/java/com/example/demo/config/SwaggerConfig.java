package com.example.demo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "UndoSchool Course Search API",
                version = "1.0",
                description = "Backend assignment implementing course search with Elasticsearch, filters, autocomplete and fuzzy search.",
                contact = @Contact(
                        name = "Karan Singh Bala",
                        email = "karanbala2001@gmail.com"
                ),
                license = @License(
                        name = "For Recruitment Assignment Use"
                )
        )
)
public class SwaggerConfig {
}