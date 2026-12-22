package jm.task.config;

import jm.task.model.Role;
import jm.task.model.User;
import jm.task.repository.RoleRepository;
import jm.task.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(
            RoleRepository roleRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Создаём роли, если их ещё нет
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(
                            new Role("ROLE_ADMIN")));

            Role userRole = roleRepository.findByName("ROLE_USER")
                    .orElseGet(() -> roleRepository.save(
                            new Role("ROLE_USER")));

            // Создаём администратора
            createUserIfNotExists(
                    userRepository,
                    passwordEncoder,
                    "APP_ADMIN_USERNAME",
                    "APP_ADMIN_PASSWORD",
                    "Admin",
                    "Administrator",
                    adminRole
            );

            // Создаём обычного пользователя
            createUserIfNotExists(
                    userRepository,
                    passwordEncoder,
                    "APP_USER_USERNAME",
                    "APP_USER_PASSWORD",
                    "Test",
                    "User",
                    userRole
            );
        };
    }

    private void createUserIfNotExists(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String usernameVariable,
            String passwordVariable,
            String name,
            String lastName,
            Role role) {

        String username = System.getenv(usernameVariable);
        String password = System.getenv(passwordVariable);

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Не заданы переменные окружения: "
                            + usernameVariable + " и " + passwordVariable);
        }

        if (userRepository.findByUsername(username).isEmpty()) {

            User user = new User(name, lastName, 30);
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setRoles(new HashSet<>(Set.of(role)));

            userRepository.save(user);
        }
    }
}
