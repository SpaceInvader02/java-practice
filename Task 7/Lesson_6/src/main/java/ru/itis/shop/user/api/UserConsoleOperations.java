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
                System.out.println("неизвестная команда");
            }
        }
    }

    private static void printUserMenu() {
        System.out.println("1. регистрация пользователя");
        System.out.println("2. вход в систему");
        System.out.println("3. найти пользователя по идентификатору");
        System.out.println("4. обновить описание пользователя по почте");
        System.out.println("5. получить информацию обо всех пользователях");
        System.out.println("6. показать информацию о пользователях с заданным описанием профиля");
        System.out.println("0. выход");
    }

    private void signUp() {
        System.out.println("сейчас будем регистрировать пользователя");
        System.out.println("введите имя:");
        String name = scanner.nextLine();
        System.out.println("введите почту:");
        String email = scanner.nextLine();
        System.out.println("введите пароль:");
        String password = scanner.nextLine();
        System.out.println("введите описание профиля:");
        String profileDescription = scanner.nextLine();

        userService.signUp(name, email, password, profileDescription);
        System.out.println("пользователь зарегистрирован");
    }

    private void signIn() {
        System.out.println("вы можете войти в приложение");
        System.out.println("введите почту:");
        String email = scanner.nextLine();
        System.out.println("введите пароль:");
        String password = scanner.nextLine();

        if (userService.signIn(email, password)) {
            System.out.println("вы вошли в приложение");
        } else {
            System.out.println("почта или пароль не верны");
        }
    }

    private void findById() {
        System.out.println("введите идентификатор:");
        Integer id = Integer.parseInt(scanner.nextLine());

        try {
            printUser(userService.getUserById(id));
        } catch (RuntimeException e) {
            System.out.println("пользователь не найден");
        }
    }

    private void updateProfileDescriptionByEmail() {
        System.out.println("введите почту:");
        String email = scanner.nextLine();
        System.out.println("введите новое описание профиля:");
        String profileDescription = scanner.nextLine();

        try {
            userService.updateProfileDescriptionByEmail(email, profileDescription);
            System.out.println("описание обновлено");
        } catch (RuntimeException e) {
            System.out.println("пользователь не найден");
        }
    }

    private void findByProfileDescription() {
        System.out.println("введите описание профиля:");
        String profileDescription = scanner.nextLine();

        printUsers(userService.getUsersByProfileDescription(profileDescription));
    }

    private void printUsers(List<UserDto> users) {
        if (users.isEmpty()) {
            System.out.println("пользователи не найдены");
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
