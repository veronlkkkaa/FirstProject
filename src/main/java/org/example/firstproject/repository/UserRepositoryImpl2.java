package org.example.firstproject.repository;

import org.example.firstproject.config.DataBase;
import org.example.firstproject.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
// репозиторий для работы с бд
public class UserRepositoryImpl2 implements UserRepository{
    @Override
    public void create(User user) throws Exception {
        Connection connection = DataBase.getConnection();
        if (connection == null) {
            throw new Exception("Не удалось подключиться к бд.");
        }
        String sqlInsertQuery = "INSERT INTO users (name_user, surname_user, email_user) VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sqlInsertQuery);
        preparedStatement.setString(1, user.getName());
        preparedStatement.setString(2, user.getSurname());
        preparedStatement.setString(3, user.getEmail());
        preparedStatement.executeUpdate(); // обновление данных(создание пользователя)
        preparedStatement.close();
    }

    @Override
    public void update(Long id, User user) throws Exception {
        Connection connection = DataBase.getConnection();
        if (connection == null) {
            throw new Exception("Не удалось подключиться к бд.");
        }
        String sqlUpdateQuery = "UPDATE users SET name_user = ?, surname_user = ?, email_user = ? WHERE id_user = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sqlUpdateQuery);
        preparedStatement.setString(1,user.getName());
        preparedStatement.setString(2,user.getSurname());
        preparedStatement.setString(3,user.getEmail());
        preparedStatement.setLong(4, id);
        preparedStatement.executeUpdate();
        preparedStatement.close();
    }

    @Override
    public void delete(Long id) throws Exception {
        Connection connection = DataBase.getConnection();
        if (connection == null) {
            throw new Exception("Не удалось подключиться к бд.");
        }

        String sqlDeleteQuery = "DELETE FROM users WHERE id_user = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sqlDeleteQuery);
        preparedStatement.setLong(1, id);
        preparedStatement.executeUpdate();
        preparedStatement.close();
    }

    @Override
    public User read(Long id) throws Exception {
        User getUserById = null;
        Connection connection = DataBase.getConnection();
        if (connection == null) {
            throw new Exception("Не удалось подключиться к бд.");
        }
        String sqlSelectQuery = "SELECT * FROM users WHERE id_user = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sqlSelectQuery);
        preparedStatement.setLong(1, id);
        ResultSet resultQuery = preparedStatement.executeQuery(); //получение данных
        if (resultQuery.next()) {
            String username = resultQuery.getString("name_user");
            String surname = resultQuery.getString("surname_user");
            String email = resultQuery.getString("email_user");
            getUserById = new User(username, surname, email);
            getUserById.setId(id);
            return getUserById;
        }
        preparedStatement.close();
        return getUserById;
    }

    @Override
    public List<User> findAll() throws Exception {
        List<User> userlist = new ArrayList<User>();
        Connection connection = DataBase.getConnection();
        if (connection == null) {
            throw new Exception("Не удалось подключиться к бд.");
        }
        String sqlSelectQuery = "SELECT * FROM users";
        PreparedStatement preparedStatement = connection.prepareStatement(sqlSelectQuery);
        ResultSet resultQuery = preparedStatement.executeQuery();
        while (resultQuery.next()) {
            userlist.add(new User(resultQuery.getLong("id_user"), resultQuery.getString("name_user"), resultQuery.getString("surname_user"), resultQuery.getString("email_user")));
        }
        preparedStatement.close();
        return userlist;

    }
}
