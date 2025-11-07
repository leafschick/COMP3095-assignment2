package ca.gbc.comp3095.assignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Assignment1Application {
    public static void main(String[] args) {
        SpringApplication.run(Assignment1Application.class, args);
    }
}