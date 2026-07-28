package org.internship.services;

import org.internship.entity.User;
import org.internship.repository.UserRepo;

import java.util.List;

public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public void createUser(User user) {
        userRepo.create(user);
        System.out.println("User created successfully.");
    }

    public User findUserById(Long id) {
        return userRepo.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public void updateUser(User user) {
        userRepo.update(user);
        System.out.println("User updated successfully.");
    }

    public void deleteUser(Long id) {
        User user = userRepo.findById(id);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        userRepo.delete(id);
        System.out.println("User deleted successfully.");
    }

    public User login(String username, String password) {
        User user = userRepo.findByUsername(username);

        if (user == null) {
            System.out.println("Username not found.");
            return null;
        }

        if (!user.getPassword().equals(password)) {
            System.out.println("Incorrect password.");
            return null;
        }

        System.out.println("Login successful.");
        return user;
    }
}