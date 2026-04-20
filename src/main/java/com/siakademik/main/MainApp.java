package com.siakademik.main;

import com.siakademik.config.DatabaseConnection;
import com.siakademik.view.LoginFrame;
import javax.swing.*;

/**
 * Main Application Entry Point
 */
public class MainApp {

    public static void main(String[] args) {
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            JOptionPane.showMessageDialog(null,
                "Gagal menghubungkan ke database!\nPastikan database sudah berjalan dan konfigurasi sudah benar.",
                "Error Koneksi",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Start GUI
        SwingUtilities.invokeLater(() -> {
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}

