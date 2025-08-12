package org.example.firstproject.config;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DataBase {
    private static final String DATABASE_PATH;
    private static final File DATABASE_CONFIG;

    static {
        DATABASE_PATH = "C:\\Users\\HUAWEI\\Downloads\\Telegram Desktop\\FirstProject\\src\\main\\resources\\dataBaseSettings";
        DATABASE_CONFIG = new File(DATABASE_PATH);
    }

    private static Map<String, String> getSource() {
        Map<String, String> sourceDb = null;
        try (Scanner scanner = new Scanner(DATABASE_CONFIG)) {

            List<String> stringList = new ArrayList<>();
            while (scanner.hasNextLine()) {
                stringList.add(scanner.nextLine());
            }
            if (stringList.isEmpty()) {
                System.out.println("Не удалось прочить файл конфигараций");
                return null;
            }
            Map<String, String> mapDataBase = stringList.stream()
                    .collect(Collectors.toMap(e -> e.split(": ")[0],
                            n -> n.split(": ")[1].replaceAll(" ", "")));

            return mapDataBase;


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return sourceDb;
    }

    public static Connection getConnection() {
        Connection connection = null;
        try {
            Map<String, String> sorceDb = getSource();
            if (sorceDb != null) {
                String url = sorceDb.get("url");
                String username = sorceDb.get("username");
                String password = sorceDb.get("password");
                connection = DriverManager.getConnection(url, username, password);
                return connection;
            } else {
                throw new Exception("Не удалось подключиться к бд");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return connection;
    }
}
