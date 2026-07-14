package ru.itis.shop.infrastructure.persistence.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DatabaseProperties {

    private static final String FILE_NAME = "database.properties";

    private final String url;
    private final String user;
    private final String password;

    private DatabaseProperties(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public static DatabaseProperties load() {
        Properties properties = new Properties();

        try (InputStream inputStream = DatabaseProperties.class.getClassLoader().getResourceAsStream(FILE_NAME)) {
            if (inputStream == null) {
                throw new IllegalStateException("файл с настройками базы данных не найден");
            }

            properties.load(inputStream);
        } catch (IOException e) {
            throw new IllegalStateException("не удалось загрузить настройки базы данных", e);
        }

        return new DatabaseProperties(
                getRequiredProperty(properties, "db.url"),
                getRequiredProperty(properties, "db.user"),
                getRequiredProperty(properties, "db.password")
        );
    }

    private static String getRequiredProperty(Properties properties, String key) {
        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("обязательное свойство не заполнено");
        }

        return value;
    }

    public String getUrl() {
        return url;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }
}
