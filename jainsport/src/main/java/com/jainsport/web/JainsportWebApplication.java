package com.jainsport.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

/**
 * Clase principal de la aplicación JainSport.
 */
@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "JainSport API",
        version = "1.0",
        description = "API del sistema web del gimnasio JainSport"
    )
)
public class JainsportWebApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        SpringApplication.run(JainsportWebApplication.class, args);
    }
}
