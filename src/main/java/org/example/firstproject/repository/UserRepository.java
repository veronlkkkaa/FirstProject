package org.example.firstproject.repository;

import org.example.firstproject.model.User;

import java.io.IOException;
import java.util.List;

public interface UserRepository {
    /**
     * CRUD - операции
     * C - create
     * R - read
     * U - update
     * D - Delete**/

    void create(User user) throws Exception;
    void update(Long id, User user) throws Exception;
    void delete(Long id) throws Exception;
    User read(Long id) throws Exception;
    List<User> findAll() throws Exception;
}