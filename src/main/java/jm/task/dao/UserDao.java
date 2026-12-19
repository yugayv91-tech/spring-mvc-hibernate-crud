package jm.task.dao;

import jm.task.model.User;
import java.util.List;

public interface UserDao {

    void saveUser(User user);

    void updateUser(User user);

    void removeUser(User user);

    User getUserById(Long id);

    List<User> getAllUsers();
}