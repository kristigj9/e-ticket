package org.internship.services;

import jakarta.persistence.EntityManager;
import org.internship.entity.User;
import org.internship.repository.UserRepo;

public class UserService {

    public static void createUser(EntityManager em, User user) {
        UserRepo.create(em, user);
        System.out.println("User created successfully.");
    }

    public static User findUserById(EntityManager em, Long id) {
        return UserRepo.findById(em, id);
    }

    public static void updateUser(EntityManager em, User user) {
        UserRepo.update(em, user);
        System.out.println("User updated successfully.");
    }

    public static void deleteUser(EntityManager em, Long id) {
        UserRepo.delete(em, id);
        System.out.println("User deleted successfully.");
    }

    public static User login(EntityManager em, String username, String password) {

        User user = UserRepo.findByUsername(em, username);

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