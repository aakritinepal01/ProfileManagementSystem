package com.profilemanagement.controller;

import com.profilemanagement.dao.UserDAO;
import com.profilemanagement.model.User;
import java.util.List;

public class UserController {
    private UserDAO userDAO = new UserDAO();

    public boolean addUser(String name, String email, String password) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        return userDAO.insertUser(user);
    }

    public void showAllUsers() {
        List<User> users = userDAO.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        for (User u : users) {
            System.out.println("ID: " + u.getId() + ", Name: " + u.getName() +
                    ", Email: " + u.getEmail() + ", Password: " + u.getPassword());
        }
    }

    public void showUserById(int id) {
        User user = userDAO.getUserById(id);
        if (user != null) {
            System.out.println("ID: " + user.getId() + ", Name: " + user.getName() +
                    ", Email: " + user.getEmail() + ", Password: " + user.getPassword());
        } else {
            System.out.println("User with ID " + id + " not found.");
        }
    }
}