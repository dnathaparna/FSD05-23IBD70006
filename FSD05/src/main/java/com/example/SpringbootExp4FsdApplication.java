package com.example.springbootexp4fsd;

import com.example.springbootexp4fsd.entity.Student;
import com.example.springbootexp4fsd.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringbootExp4FsdApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootExp4FsdApplication.class, args);
    }

    // Preload one student
    @Bean
    CommandLineRunner initDatabase(StudentRepository repository) {
        return args -> {
            repository.save(new Student("Gouranga", 21, "gauravkdey2004731@gmail.com"));
        };
    }
}