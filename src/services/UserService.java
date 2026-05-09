package services;

import models.User;
import repositories.UserRepository;

import java.util.List;
import java.util.UUID;

public class UserService {
    private UserRepository userRepository;
    private User loggedInUser;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.loggedInUser = null;
    }

    public boolean register(String username, String password, String role) {
        if (userRepository.findByUsername(username) != null) {
            return false; // Username already exists
        }

        String id = UUID.randomUUID().toString();
        User newUser = new User(id, username, password, role);
        userRepository.save(newUser);
        return true;
    }

    public boolean login(String username, String password) {
        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            loggedInUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        loggedInUser = null;
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public User getUserById(String userId) {
        return userRepository.findById(userId);
    }

    // Admin Feature
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Admin Feature
    public boolean removeUser(String username) {
        return userRepository.removeByUsername(username);
    }
}
