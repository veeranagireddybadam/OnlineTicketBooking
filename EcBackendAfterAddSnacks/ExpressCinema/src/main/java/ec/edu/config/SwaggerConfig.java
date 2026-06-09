package ec.edu.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI expressCinemaOpenAPI() {
        return new OpenAPI()
                .info(new Info()
//                        .title("ExpressCinema API")
//                        .description("ExpressCinema API documentation")
//                        .version("1.0.0")
//                        .contact(new Contact()
//                                .name("ExpressCinema Team")
//                                .email("support@expresscinema.com")
//                                .url("https://www.expresscinema.com"))
//                        .license(new License()
//                                .name("MIT License")
//                                .url("https://opensource.org/licenses/MIT"))
                )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:2025/expresscinema")
                                .description("Local")
                ))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("Bearer Authentication",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .bearerFormat("JWT")
                                        .scheme("bearer")
                                        .description("Please provide JWT token for authentication")));
    }
}
