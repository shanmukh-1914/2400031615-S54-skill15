package com.klu.skill15;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.klu.skill15.entity.User;
import com.klu.skill15.repository.UserRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {

            if (repo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("1234");
                admin.setRole("ADMIN");
                repo.save(admin);
            }

            if (repo.findByUsername("emp").isEmpty()) {
                User emp = new User();
                emp.setUsername("emp");
                emp.setPassword("1234");
                emp.setRole("EMPLOYEE");
                repo.save(emp);
            }

            System.out.println("✅ Sample users inserted");
        };
    }
}