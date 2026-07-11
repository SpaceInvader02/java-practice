package ru.itis.shop.user.application;

import ru.itis.shop.user.domain.User;
import ru.itis.shop.user.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void signUp(String email, String password, String profileDescription) {
        User user = new User(email, password, profileDescription);
        userRepository.save(user);
    }

    public boolean signIn(String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isPresent()) {
            return userOptional.get().getPassword().equals(password);
        } else return false;
    }

    public Optional<String> findEmailById(String id) {
        return userRepository.findById(id)
                .map(User::getEmail);
    }

    public boolean updateProfileDescription(String email, String profileDescription) {
        Optional<User> userOptional = userRepository.findByEmail(email);

        if (!userOptional.isPresent()) {
            return false;
        }

        User user = userOptional.get();
        user.setProfileDescription(profileDescription);
        userRepository.update(user);
        return true;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
}
