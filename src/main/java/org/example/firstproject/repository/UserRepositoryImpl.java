package org.example.firstproject.repository;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.example.firstproject.model.User;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRepositoryImpl implements UserRepository {
    final String FILE_PATH = "C:\\Users\\HUAWEI\\Downloads\\Telegram Desktop\\FirstProject\\src\\main\\resources\\user";
    final File USER_DB = new File(FILE_PATH);

    @Override
    public void create(User user) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(USER_DB, true));
            User newUser = new User(user.getName(), user.getSurname(), user.getEmail());
            List<String> userData = new ArrayList<>();
            Scanner scanner = new Scanner(USER_DB);
            while (scanner.hasNextLine()){
                userData.add(scanner.nextLine());
            }
            if (userData.isEmpty()) {
                newUser.setId(1l);
            } else {
                long idUser = Long.parseLong(userData
                        .get(userData.size() - 1)
                        .split("\\s")[0]);
                idUser++;
                newUser.setId(idUser);
            }
            String userDataString = newUser.getId() + "\t"
                    + newUser.getName() + "\t" +
                    newUser.getSurname() + "\t" + newUser.getEmail();
            writer.println(userDataString);
            writer.flush();
            writer.close();
            scanner.close();
        } catch (IOException e) {
            System.out.println("Файл не обнаружен: " + e.getMessage());
        }
    }

    @Override
    public void update(Long id, User user) throws IOException {
        List<User> userList = findAll();
        User updateUser = userList.stream().filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
        updateUser.setId(id);
        updateUser.setName(user.getName());
        updateUser.setSurname(user.getSurname());
        updateUser.setEmail(user.getEmail());
        PrintWriter printWriter = new PrintWriter(new FileWriter(USER_DB));
        userList.forEach(s -> printWriter.println(s.getId() + "\t" + s.getName() + "\t" +
                s.getSurname() + "\t" + s.getEmail()));
        printWriter.flush();
        printWriter.close();
    }


    @Override
    public void delete(Long id) {
        try (Scanner scanner = new Scanner(USER_DB)){
            List<String> lines = new ArrayList<>();
            while (scanner.hasNextLine()){
                lines.add(scanner.nextLine());
            }
            User deleteUser = lines
                    .stream()
                    .filter(e -> Long.parseLong(e.split("\\s")[0]) == id)
                    .map(s -> {String[] dataUser = s.split("\\s");
                return new User(Long.parseLong(dataUser[0]), dataUser[1], dataUser[2], dataUser[3]);
            }).findFirst().orElse(null);
            List<User> getAllUser = findAll();
            if (getAllUser.contains(deleteUser)) {
                getAllUser.remove(deleteUser);
                PrintWriter printwriter = new PrintWriter(new FileWriter(USER_DB));
                getAllUser.forEach(s -> printwriter.println(s.getId() + "\t" + s.getName()
                        + "\t" + s.getSurname() + "\t" + s.getEmail()));
                printwriter.flush();
                printwriter.close();
            } else {
                System.out.println("Такого пользователя нет((");
            }

        } catch (IOException e) {
            System.out.println("Файл не обнаружен: " + e.getMessage());
        }
    }

    @Override
    public User read(Long id) {
        try (Scanner scanner = new Scanner(USER_DB)) {
            List<String> lines = new ArrayList<>();
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine());
            }

            return lines.stream()
                    .map(line -> line.split("\\s+"))
//                    .filter(parts -> parts.length == 4)
                    .filter(parts -> parts[0].equals(id.toString()))
                    .findFirst()
                    .map(parts -> new User(
                            Long.parseLong(parts[0]),
                            parts[1],
                            parts[2],
                            parts[3]))
                    .orElse(null);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<User> findAll() {
        try (Scanner scanner = new Scanner(USER_DB)) {
            List<String> lines = new ArrayList<>();
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine());
            }
            List<User> userList = new ArrayList<>();
            lines.forEach(e -> {
                String[] userData = e.split("\\s");
                User user = new User(Long.parseLong(userData[0]), userData[1], userData[2], userData[3]);
                userList.add(user);
            });
            return userList;
        } catch (IOException e) {
            System.out.println("Файл не обнаружен: " + e.getMessage());
        }
        return null;
    }
}