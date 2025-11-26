package com.example.courses.config;

import com.example.courses.model.Course;
import com.example.courses.repository.CourseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(CourseRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                var c1 = new Course();
                c1.setTitle("Introdução ao Java");
                c1.setDescription("Conceitos básicos de Java e Orientação a Objetos.");
                c1.setHours(40);
                c1.setPrice(199.90);
                repo.save(c1);

                var c2 = new Course();
                c2.setTitle("Spring Boot Essencial");
                c2.setDescription("Criação de aplicações web com Spring Boot.");
                c2.setHours(32);
                c2.setPrice(249.90);
                repo.save(c2);
            }
        };
    }
}
