package br.edu.cursosifpb.barbeariaIFPB.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI configurarSwagger(){
        return new OpenAPI()
                .info(new Info()
                        .title("API de Cursos - IFPB")
                        .version("1.0")
                        .description("Documentação da API desenvolvida na disciplina de Backend para Web. " +
                                "Esta API permite gerenciar uma barbearia com JWT.")
                        .contact(new Contact()
                                .name("Clebio Luis")
                                .email("cxcleio@gmail.com")))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth",
                                new SecurityScheme()
                                        .name("bearerAuth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        ))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}


