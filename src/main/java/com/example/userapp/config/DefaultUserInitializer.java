package com.example.userapp.config;

import com.example.userapp.model.User;
import com.example.userapp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DefaultUserInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DefaultUserInitializer.class);
    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public DefaultUserInitializer(UserRepository repository,
                                  PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {

        if (repository.findByEmail("admin@email.com").isEmpty()) {

            User user = new User();
            user.setEmail("admin@email.com");
            user.setPassword(encoder.encode("123456"));
            user.setName("Admin");
            log.info(user.getPassword());

            repository.save(user);
        }
    }
}