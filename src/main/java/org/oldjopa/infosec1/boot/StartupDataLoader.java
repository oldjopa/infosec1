package org.oldjopa.infosec1.boot;

import org.oldjopa.infosec1.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupDataLoader implements CommandLineRunner {

    private final UserService userService;

    public StartupDataLoader(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userService.findByUsername("test").isEmpty()) {
            userService.createUser("test", "secret123");
            System.out.println("Created user: test / secret123");
        }
    }
}