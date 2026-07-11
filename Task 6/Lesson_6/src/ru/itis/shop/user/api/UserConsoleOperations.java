package ru.itis.shop.user.api;

import ru.itis.shop.user.api.dto.UserDto;
import ru.itis.shop.user.application.UserService;

import java.util.List;
import java.util.Scanner;

public class UserConsoleOperations {

    private final UserService userService;
    private final Scanner scanner;

    public UserConsoleOperations(UserService userService) {
        this.userService = userService;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        printUserMenu();

        if (!scanner.hasNextLine()) {
            System.exit(0);
        }

        String command = scanner.nextLine().replace("\u0000", "").trim();

        switch (command) {
            case "1": {
                signUp();
                break;
            }
            case "2": {
                signIn();
                break;
            }
            case "3": {
                findById();
                break;
            }
            case "4": {
                updateProfileDescriptionByEmail();
                break;
            }
            case "5": {
                printUsers(userService.getAllUsers());
                break;
            }
            case "6": {
                findByProfileDescription();
                break;
            }
            case "0": {
                System.exit(0);
                break;
            }
            default: {
                System.out.println("Неизвестная команда");
            }
        }
    }

    private static void printUserMenu() {
        System.out.println("1. Регистрация пользователя");
        System.out.println("2. Вход в систему");
        System.out.println("3. Найти пользователя по id");
        System.out.println("4. Обновить описание пользователя по почте");
        System.out.println("5. Получить информацию обо всех пользователях");
        System.out.println("6. Показать информацию о пользователях с заданным описанием профиля");
        System.out.println("0. Выход");
    }

    private void signUp() {
        System.out.println("Сейчас будем регистрировать пользователя");
        System.out.println("Введите name:");
        String name = scanner.nextLine();
        System.out.println("Введите email:");
        String email = scanner.nextLine();
        System.out.println("Введите password:");
        String password = scanner.nextLine();
        System.out.println("Введите описание профиля:");
        String profileDescription = scanner.nextLine();

        userService.signUp(name, email, password, profileDescription);
        System.out.println("Пользователь зарегистрирован");
    }

    private void signIn() {
        System.out.println("Вы можете войти в приложение");
        System.out.println("Введите email:");
        String email = scanner.nextLine();
        System.out.println("Введите password:");
        String password = scanner.nextLine();

        if (userService.signIn(email, password)) {
            System.out.println("Вы вошли в приложение");
        } else {
            System.out.println("Email или пароль не верны");
        }
    }

    private void findById() {
        System.out.println("Введите id:");
        Integer id = Integer.parseInt(scanner.nextLine());

        try {
            printUser(userService.getUserById(id));
        } catch (RuntimeException e) {
            System.out.println("Пользователь не найден");
        }
    }

    private void updateProfileDescriptionByEmail() {
        System.out.println("Введите email:");
        String email = scanner.nextLine();
        System.out.println("Введите новое описание профиля:");
        String profileDescription = scanner.nextLine();

        try {
            userService.updateProfileDescriptionByEmail(email, profileDescription);
            System.out.println("Описание обновлено");
        } catch (RuntimeException e) {
            System.out.println("Пользователь не найден");
        }
    }

    private void findByProfileDescription() {
        System.out.println("Введите описание профиля:");
        String profileDescription = scanner.nextLine();

        printUsers(userService.getUsersByProfileDescription(profileDescription));
    }

    private void printUsers(List<UserDto> users) {
        if (users.isEmpty()) {
            System.out.println("Пользователи не найдены");
            return;
        }

        for (UserDto user : users) {
            printUser(user);
        }
    }

    private void printUser(UserDto user) {
        System.out.println(user.getId() + " " + user.getName() + " " + user.getEmail() + " " + user.getProfileDescription());
    }
}
