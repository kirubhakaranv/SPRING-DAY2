package org.example.config;


import org.example.Engine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Myconfig {
    @Bean
    public Engine engine{
        return new Engine();
    }
    
}
