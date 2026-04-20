package com.siakademik.service;

import com.siakademik.dao.UserDAO;
import com.siakademik.model.User;
import com.siakademik.utils.PasswordUtil;

/**
 * Service untuk Authentication
 */
public class AuthService {

    /**
     * Login user
     *
     * @param username Username
     * @param password Password (plain text)
     * @return User object jika berhasil, null jika gagal
     */
    public static User login(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return null;
        }

        User user = UserDAO.getByUsername(username);
        if (user != null && PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
            return user;
        }
        return null;
    }

    /**
     * Register user baru
     *
     * @param username Username
     * @param password Password (plain text)
     * @param role Role (ADMIN/OPERATOR)
     * @param namaLengkap Nama lengkap
     * @return true jika berhasil
     */
    public static boolean register(String username, String password, String role, String namaLengkap) {
        // Check if username already exists
        if (UserDAO.getByUsername(username) != null) {
            return false;
        }

        String passwordHash = PasswordUtil.hashPassword(password);
        User user = new User(username, passwordHash, role, namaLengkap);
        return UserDAO.create(user);
    }

    /**
     * Change password
     *
     * @param userId ID user
     * @param oldPassword Password lama (plain text)
     * @param newPassword Password baru (plain text)
     * @return true jika berhasil
     */
    public static boolean changePassword(int userId, String oldPassword, String newPassword) {
        User user = UserDAO.getById(userId);
        if (user == null) {
            return false;
        }

        // Verify old password
        if (!PasswordUtil.verifyPassword(oldPassword, user.getPasswordHash())) {
            return false;
        }

        // Update with new password
        user.setPasswordHash(PasswordUtil.hashPassword(newPassword));
        return UserDAO.update(user);
    }

    /**
     * Validate user role
     *
     * @param user User object
     * @param requiredRole Required role
     * @return true jika user memiliki role yang diperlukan
     */
    public static boolean validateRole(User user, String requiredRole) {
        return user != null && requiredRole != null && user.getRole().equals(requiredRole);
    }

    /**
     * Check if user is admin
     *
     * @param user User object
     * @return true jika user adalah admin
     */
    public static boolean isAdmin(User user) {
        return validateRole(user, "ADMIN");
    }

    /**
     * Check if user is operator
     *
     * @param user User object
     * @return true jika user adalah operator
     */
    public static boolean isOperator(User user) {
        return validateRole(user, "OPERATOR");
    }
}

