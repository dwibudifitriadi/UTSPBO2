package com.siakademik.controller;

import com.siakademik.model.User;
import com.siakademik.service.AuthService;
import com.siakademik.utils.SessionManager;

/**
 * Controller untuk Login
 */
public class LoginController {

    /**
     * Authenticate user
     *
     * @param username Username
     * @param password Password
     * @return true jika login berhasil
     */
    public static boolean authenticate(String username, String password) {
        User user = AuthService.login(username, password);
        if (user != null) {
            SessionManager.getInstance().setCurrentUser(user);
            return true;
        }
        return false;
    }

    /**
     * Logout user
     */
    public static void logout() {
        SessionManager.getInstance().logout();
    }

    /**
     * Get current user
     *
     * @return User yang sedang login
     */
    public static User getCurrentUser() {
        return SessionManager.getInstance().getCurrentUser();
    }

    /**
     * Check if user sudah login
     *
     * @return true jika user sudah login
     */
    public static boolean isLoggedIn() {
        return SessionManager.getInstance().isLoggedIn();
    }
}

