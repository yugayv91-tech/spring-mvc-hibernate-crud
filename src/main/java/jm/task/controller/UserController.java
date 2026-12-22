
package jm.task.controller;

import jakarta.validation.Valid;
import jm.task.model.Role;
import jm.task.model.User;
import jm.task.repository.RoleRepository;
import jm.task.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserService userService;
    private final RoleRepository roleRepository;

    public UserController(UserService userService,
                          RoleRepository roleRepository) {
        this.userService = userService;
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @GetMapping("/new")
    public String newUser(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("selectedRoleIds", List.of());
        addRoles(model);
        return "user-form";
    }

    @PostMapping("/save")
    public String saveUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
            @RequestParam(value = "roleIds", required = false)
            List<Long> roleIds,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("selectedRoleIds",
                    roleIds == null ? List.of() : roleIds);
            addRoles(model);
            return "user-form";
        }

        user.setRoles(resolveRoles(roleIds));
        userService.saveUser(user);

        return "redirect:/admin/users";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id);

        if (user == null) {
            return "redirect:/admin/users";
        }

        model.addAttribute("user", user);
        model.addAttribute("selectedRoleIds",
                user.getRoles().stream()
                        .map(Role::getId)
                        .toList());

        addRoles(model);
        return "user-form";
    }

    @PostMapping("/update")
    public String updateUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
            @RequestParam(value = "roleIds", required = false)
            List<Long> roleIds,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("selectedRoleIds",
                    roleIds == null ? List.of() : roleIds);
            addRoles(model);
            return "user-form";
        }

        user.setRoles(resolveRoles(roleIds));
        userService.updateUser(user);

        return "redirect:/admin/users";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        User user = userService.getUserById(id);

        if (user != null) {
            userService.removeUser(user);
        }

        return "redirect:/admin/users";
    }

    private void addRoles(Model model) {
        model.addAttribute("roles", roleRepository.findAll());
    }

    private Set<Role> resolveRoles(List<Long> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            throw new IllegalArgumentException(
                    "Необходимо выбрать хотя бы одну роль");
        }

        List<Role> roles = roleRepository.findAllById(roleIds);

        if (roles.size() != new HashSet<>(roleIds).size()) {
            throw new IllegalArgumentException("Некорректная роль");
        }

        return new HashSet<>(roles);
    }
}
