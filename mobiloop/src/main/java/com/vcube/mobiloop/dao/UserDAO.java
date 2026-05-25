package com.vcube.mobiloop.dao;

import java.util.List;

import com.vcube.mobiloop.model.User;

public interface UserDAO {
	 // Register new user
    boolean registerUser(User user);

    // Login user
    User loginUser(String email, String password);

    // Get all users (for admin)
    List<User> getAllUsers();

    // Delete user
    boolean deleteUser(int userId);

}
