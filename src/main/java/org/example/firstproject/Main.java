package org.example.firstproject;

import org.example.firstproject.config.DataBase;
import org.example.firstproject.model.User;
import org.example.firstproject.repository.UserRepository;
import org.example.firstproject.repository.UserRepositoryImpl;
import org.example.firstproject.repository.UserRepositoryImpl2;
import org.example.firstproject.service.UserService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//        DataBase.getSource().entrySet().forEach(System.out::println);
//        Scanner scanner = new Scanner(System.in);
        UserRepository userRepository = new UserRepositoryImpl2();
        UserService userService = new UserService(userRepository);
//        System.out.println(userService.getUserById(1));
//        System.out.println(Arrays.toString(userService.getAllUsers().toArray()));
//        userService.delete(1);
        userService.updateUser(2l, new User("Maks", "Developer", "maks@gmail.com"));
//        User user = createUser(scanner);
//        userService.create(user);
//        System.out.println(userService.getUserById(2));
//        userService.getAllUsers().forEach(System.out::println);
//        userService.delete(3);
//        try {
//            userService.updateUser(1L, new User("Соня", "Логинова", "jngkelf@mail.ru"));
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }

    public static User createUser(Scanner scanner) {
        System.out.println("Введите имя: ");
        String name = scanner.nextLine();
        System.out.println("Введите фамилию: ");
        String surname = scanner.nextLine();
        System.out.println("Введите почту: ");
        String email = scanner.nextLine();
        return new User(name, surname, email);
    }
}