package com.example.student_management.Student.controller;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management API")
                        .version("1.0")
                        .description("API documentation for Student Management System")
                        .contact(new Contact()
                                .name("Manisha")
                                .email("manishapentapati@gmail.com")
                                .url("https://www.linkedin.com/in/manisha-raghava-revathi-pentapati")));
    }
}