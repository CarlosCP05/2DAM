package org.practica.pruebasspring2fa.data.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DataLoader {

    @Bean
    ApplicationRunner cargarUsuarios() {
        return args -> {

        };
    }
}
