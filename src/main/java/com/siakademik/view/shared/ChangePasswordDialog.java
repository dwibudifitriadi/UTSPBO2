package com.siakademik.view.shared;

import com.siakademik.controller.LoginController;
import com.siakademik.service.AuthService;
import javax.swing.*;
import java.awt.*;

/**
 * Dialog untuk Ganti Password
 */
public class ChangePasswordDialog extends JDialog {
    private JPasswordField tfOldPassword;
    private JPasswordField tfNewPassword;
    private JPasswordField tfConfirmPassword;
    private JButton btnSave, btnCancel;

    public ChangePasswordDialog(JFrame parent) {
        super(parent, "Ganti Password", true);
        setSize(400, 250);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Old password
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Password Lama:"), gbc);
        tfOldPassword = new JPasswordField(15);
        gbc.gridx = 1; gbc.weightx = 0.7;
        formPanel.add(tfOldPassword, gbc);

        // New password
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Password Baru:"), gbc);
        tfNewPassword = new JPasswordField(15);
        gbc.gridx = 1; gbc.weightx = 0.7;
        formPanel.add(tfNewPassword, gbc);

        // Confirm password
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Konfirmasi Password:"), gbc);
        tfConfirmPassword = new JPasswordField(15);
        gbc.gridx = 1; gbc.weightx = 0.7;
        formPanel.add(tfConfirmPassword, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnSave = new JButton("Simpan");
        btnSave.setBackground(new Color(46, 204, 113));
        btnSave.setForeground(Color.WHITE);
        btnSave.addActionListener(e -> handleSave());

        btnCancel = new JButton("Batal");
        btnCancel.setBackground(new Color(231, 76, 60));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void handleSave() {
        String oldPassword = new String(tfOldPassword.getPassword());
        String newPassword = new String(tfNewPassword.getPassword());
        String confirmPassword = new String(tfConfirmPassword.getPassword());

        if (oldPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Password baru tidak cocok!");
            tfNewPassword.setText("");
            tfConfirmPassword.setText("");
            return;
        }

        if (newPassword.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password baru minimal 6 karakter!");
            return;
        }

        int userId = LoginController.getCurrentUser().getId();
        if (AuthService.changePassword(userId, oldPassword, newPassword)) {
            JOptionPane.showMessageDialog(this, "Password berhasil diubah!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Password lama tidak sesuai!", "Error", JOptionPane.ERROR_MESSAGE);
            tfOldPassword.setText("");
        }
    }
}

