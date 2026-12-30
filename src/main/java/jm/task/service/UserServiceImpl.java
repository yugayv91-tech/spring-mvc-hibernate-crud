package jm.task.service;

import jm.task.model.Role;
import jm.task.model.User;
import jm.task.repository.RoleRepository;
import jm.task.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void saveUser(User user) {
        validateUsername(user.getUsername());

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new IllegalArgumentException("Пароль обязателен");
        }

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Такой логин уже существует");
        }

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            Role userRole = roleRepository.findByName("ROLE_USER")
                    .orElseThrow(() -> new IllegalStateException(
                            "Роль ROLE_USER не найдена"));

            user.setRoles(new HashSet<>(List.of(userRole)));
        } else {
            user.setRoles(new HashSet<>(user.getRoles()));
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);
    }

    @Override
    public void updateUser(User user) {
        User existingUser = userRepository.findById(user.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Пользователь не найден"));

        validateUsername(user.getUsername());

        userRepository.findByUsername(user.getUsername())
                .ifPresent(foundUser -> {
                    if (!foundUser.getId().equals(existingUser.getId())) {
                        throw new IllegalArgumentException(
                                "Такой логин уже существует");
                    }
                });

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            throw new IllegalArgumentException(
                    "Необходимо выбрать хотя бы одну роль");
        }

        existingUser.setName(user.getName());
        existingUser.setLastName(user.getLastName());
        existingUser.setAge(user.getAge());
        existingUser.setUsername(user.getUsername());

        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            existingUser.setPassword(
                    passwordEncoder.encode(user.getPassword()));
        }

        existingUser.setRoles(new HashSet<>(user.getRoles()));
    }

    @Override
    public void removeUser(User user) {
        userRepository.delete(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    private void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Логин обязателен");
        }
    }
}
