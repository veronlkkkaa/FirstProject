package org.example.firstproject.service;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.example.firstproject.model.User;
import org.example.firstproject.repository.UserRepository;

import java.io.IOException;
import java.util.List;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserService {
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void create(User user) {
        try {
            userRepository.create(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public User getUserById(long id) {
        try {
            return userRepository.read(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> getAllUsers() {
        try {
            return userRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(long id) {
        try {
            userRepository.delete(id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void updateUser(Long id, User user) {
        try {
            userRepository.update(id, user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
