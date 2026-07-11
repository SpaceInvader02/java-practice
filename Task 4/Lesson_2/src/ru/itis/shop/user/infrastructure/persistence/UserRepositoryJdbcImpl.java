package ru.itis.shop.user.infrastructure.persistence;

import ru.itis.shop.user.domain.User;
import ru.itis.shop.user.repository.UserRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepositoryJdbcImpl implements UserRepository {

    private static final String CREATE_TABLE_SQL = "create table if not exists users (" +
            "id varchar(255) primary key, " +
            "name varchar(255) not null, " +
            "email varchar(255) not null, " +
            "password varchar(255), " +
            "profile_description text" +
            ")";

    private static final String FIND_ALL_SQL = "select id, name, email from users";

    private final String url;
    private final String username;
    private final String password;

    public UserRepositoryJdbcImpl(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    @Override
    public void save(User user) {
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return null;
    }

    @Override
    public Optional<User> findById(String id) {
        return null;
    }

    @Override
    public void update(User user) {
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(url, username, password);
             Statement statement = connection.createStatement();
             ResultSet resultSet = getUsersResultSet(statement)) {

            while (resultSet.next()) {
                User user = new User(
                        resultSet.getString("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        null,
                        null
                );
                users.add(user);
            }
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        }

        return users;
    }

    private ResultSet getUsersResultSet(Statement statement) throws SQLException {
        statement.executeUpdate(CREATE_TABLE_SQL);
        return statement.executeQuery(FIND_ALL_SQL);
    }
}
