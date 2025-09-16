package com.vben.admin.config;

import com.vben.admin.entity.User;
import com.vben.admin.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize mock users
        if (userRepository.count() == 0) {
            User vben = new User();
            vben.setUsername("vben");
            vben.setPassword("123456");
            vben.setRealName("Vben");
            vben.setRoles(List.of("super"));
            userRepository.save(vben);

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("123456");
            admin.setRealName("Admin");
            admin.setRoles(List.of("admin"));
            admin.setHomePath("/workspace");
            userRepository.save(admin);

            User jack = new User();
            jack.setUsername("jack");
            jack.setPassword("123456");
            jack.setRealName("Jack");
            jack.setRoles(List.of("user"));
            jack.setHomePath("/analytics");
            userRepository.save(jack);
        }
    }
}
