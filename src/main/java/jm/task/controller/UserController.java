package jm.task.controller;

import jakarta.validation.Valid;
import jm.task.model.Role;
import jm.task.model.User;
import jm.task.service.RoleService;
import jm.task.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserService userService;
    private final RoleService roleService;

    public UserController(UserService userService,
                          RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    // Получение списка пользователей
    @GetMapping
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        addRoles(model);

        return "users";
    }

    // Открытие формы добавления пользователя
    @GetMapping("/new")
    public String newUser(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("selectedRoleIds", List.of());

        addRoles(model);

        return "user-form";
    }

    // Сохранение нового пользователя
    @PostMapping("/save")
    public String saveUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
            @RequestParam(value = "roleIds", required = false)
            List<Long> roleIds,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute(
                    "selectedRoleIds",
                    roleIds == null ? List.of() : roleIds
            );

            addRoles(model);

            return "user-form";
        }

        user.setRoles(resolveRoles(roleIds));

        try {
            userService.saveUser(user);

        } catch (IllegalArgumentException ex) {

            bindingResult.rejectValue(
                    "username",
                    "duplicate",
                    ex.getMessage()
            );

            model.addAttribute("selectedRoleIds", roleIds);

            addRoles(model);

            return "user-form";
        }

        return "redirect:/admin/users";
    }

    // Открытие отдельной страницы редактирования
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model) {

        User user = userService.getUserById(id);

        if (user == null) {
            return "redirect:/admin/users";
        }

        model.addAttribute("user", user);

        model.addAttribute(
                "selectedRoleIds",
                user.getRoles()
                        .stream()
                        .map(Role::getId)
                        .toList()
        );

        addRoles(model);

        return "user-form";
    }

    // Обновление пользователя
    @PostMapping("/update")
    public String updateUser(
            @Valid @ModelAttribute("user") User user,
            BindingResult bindingResult,
            @RequestParam(value = "roleIds", required = false)
            List<Long> roleIds,
            Model model) {

        if (bindingResult.hasErrors()) {

            model.addAttribute(
                    "selectedRoleIds",
                    roleIds == null ? List.of() : roleIds
            );

            addRoles(model);

            return "user-form";
        }

        user.setRoles(resolveRoles(roleIds));

        try {
            userService.updateUser(user);

        } catch (IllegalArgumentException ex) {

            bindingResult.rejectValue(
                    "username",
                    "duplicate",
                    ex.getMessage()
            );

            model.addAttribute("selectedRoleIds", roleIds);

            addRoles(model);

            return "user-form";
        }

        return "redirect:/admin/users";
    }

    // Удаление пользователя
    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        User user = userService.getUserById(id);

        if (user != null) {
            userService.removeUser(user);
        }

        return "redirect:/admin/users";
    }

    // Добавление списка доступных ролей в Model
    private void addRoles(Model model) {
        model.addAttribute("roles", roleService.getAllRoles());
    }

    // Получение ролей по их ID
    private Set<Role> resolveRoles(List<Long> roleIds) {
        return roleService.getRolesByIds(roleIds);
    }
}
