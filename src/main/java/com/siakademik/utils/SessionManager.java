package com.siakademik.utils;

import com.siakademik.model.User;

/**
 * Manager untuk menyimpan session user yang login
 */
public class SessionManager {
    private static SessionManager instance;
    private User currentUser;

    private SessionManager() {
    }

    /**
     * Get instance singleton
     *
     * @return Instance SessionManager
     */
    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    /**
     * Set user yang sedang login
     *
     * @param user User yang login
     */
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    /**
     * Get user yang sedang login
     *
     * @return User yang login
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Get ID user yang sedang login
     *
     * @return ID user atau -1 jika tidak ada user yang login
     */
    public int getCurrentUserId() {
        if (currentUser == null) {
            return -1;
        }
        return currentUser.getId();
    }

    /**
     * Get username user yang sedang login
     *
     * @return Username user atau null jika tidak ada user yang login
     */
    public String getCurrentUsername() {
        if (currentUser == null) {
            return null;
        }
        return currentUser.getUsername();
    }

    /**
     * Get role user yang sedang login
     *
     * @return Role user atau null jika tidak ada user yang login
     */
    public String getCurrentRole() {
        if (currentUser == null) {
            return null;
        }
        return currentUser.getRole();
    }

    /**
     * Check apakah user adalah ADMIN
     *
     * @return true jika user adalah ADMIN
     */
    public boolean isAdmin() {
        if (currentUser == null) {
            return false;
        }
        return "ADMIN".equals(currentUser.getRole());
    }

    /**
     * Check apakah user adalah OPERATOR
     *
     * @return true jika user adalah OPERATOR
     */
    public boolean isOperator() {
        if (currentUser == null) {
            return false;
        }
        return "OPERATOR".equals(currentUser.getRole());
    }

    /**
     * Check apakah user sudah login
     *
     * @return true jika user sudah login
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Clear session (logout)
     */
    public void logout() {
        currentUser = null;
    }
}

