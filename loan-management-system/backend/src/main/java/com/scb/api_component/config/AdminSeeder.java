package com.scb.api_component.config;

import com.scb.api_component.model.Role;
import com.scb.api_component.model.User;
import com.scb.api_component.repository.UserRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminSeeder {

    @Bean
    ApplicationRunner seedAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            String email = "admin@test.com";
            if (!users.existsByEmail(email)) {
                User u = new User();
                u.setEmail(email);
                u.setPassword(encoder.encode("Passw0rd!"));
                u.setRole(Role.ADMIN);
                u.setName("System Admin");
                u.setPhone("0000000000");
                users.save(u);
                System.out.println("[Seed] Admin user created: " + email);
            }
        };
    }
}
