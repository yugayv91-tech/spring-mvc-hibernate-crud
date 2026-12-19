package jm.task.service;

import jm.task.model.User;
import java.util.List;

public interface UserService {

    void saveUser(User user);

    void updateUser(User user);

    void removeUser(User user);

    User getUserById(Long id);

    List<User> getAllUsers();
}