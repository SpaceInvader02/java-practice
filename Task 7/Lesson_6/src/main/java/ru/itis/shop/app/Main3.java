package ru.itis.shop.app;

import ru.itis.shop.infrastructure.persistence.jdbc.DatabaseProperties;

import java.sql.*;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DatabaseProperties databaseProperties = DatabaseProperties.load();

        try (Connection connection = DriverManager
                .getConnection(databaseProperties.getUrl(), databaseProperties.getUser(), databaseProperties.getPassword())) {

            // insert into account(email, password) values('mail@gmail.com', 'qwerty007');

            String email = scanner.nextLine();
            String password = scanner.nextLine();

            try (PreparedStatement preparedStatement = connection.prepareStatement("insert into account(email, password) values(?, ?)")) {

                preparedStatement.setString(1, email);
                preparedStatement.setString(2, password);

                int affectedRowsCount = preparedStatement.executeUpdate();

                if (affectedRowsCount != 1) {
                    throw new SQLException("не удалось добавить запись");
                }

                System.out.println("добавлено");
            }
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }
    }
}
