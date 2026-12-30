package jm.task.service;

import jm.task.model.Role;
import jm.task.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Set<Role> getRolesByIds(List<Long> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            throw new IllegalArgumentException(
                    "Необходимо выбрать хотя бы одну роль");
        }

        Set<Long> uniqueRoleIds = new HashSet<>(roleIds);
        List<Role> roles = roleRepository.findAllById(uniqueRoleIds);

        if (roles.size() != uniqueRoleIds.size()) {
            throw new IllegalArgumentException("Некорректная роль");
        }

        return new HashSet<>(roles);
    }
}