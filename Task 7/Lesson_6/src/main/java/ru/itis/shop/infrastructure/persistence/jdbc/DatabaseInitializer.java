package ru.itis.shop.infrastructure.persistence.jdbc;

import javax.sql.DataSource;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    private static final String SCHEMA_FILE_NAME = "schema.sql";

    private final DataSource dataSource;

    public DatabaseInitializer(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void initialize() {
        String sql = readResource(SCHEMA_FILE_NAME);

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Cannot initialize database schema", e);
        }
    }

    private String readResource(String fileName) {
        InputStream inputStream = DatabaseInitializer.class.getClassLoader().getResourceAsStream(fileName);

        if (inputStream == null) {
            throw new IllegalStateException("File " + fileName + " not found");
        }

        StringBuilder sql = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;

            while ((line = reader.readLine()) != null) {
                sql.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + fileName, e);
        }

        return sql.toString();
    }
}
