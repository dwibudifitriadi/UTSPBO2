package com.siakademik.view.admin;

import com.siakademik.dao.UserDAO;
import com.siakademik.model.User;
import com.siakademik.utils.PasswordUtil;
import com.siakademik.utils.SessionManager;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Form Manajemen User (Admin only)
 */
public class UserManagementForm extends JPanel {
    private static final Color MODE_ADD_COLOR = new Color(39, 174, 96);
    private static final Color MODE_EDIT_COLOR = new Color(41, 128, 185);

    private JTable tableData;
    private JTextField tfUsername;
    private JTextField tfNamaLengkap;
    private JPasswordField pfPassword;
    private JComboBox<String> cbRole;
    private JTextField tfSearch;
    private JLabel lblSummary;
    private JLabel lblMode;
    private JLabel lblSelectedUser;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;

    private Integer selectedUserId;
    private TableRowSorter<DefaultTableModel> rowSorter;

    public UserManagementForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createToolbarPanel(), BorderLayout.CENTER);
        add(createTablePanel(), BorderLayout.SOUTH);

        loadData();
        setFormModeAdd();
        initKeyboardShortcuts();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Form User"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panel.add(new JLabel("Username:"), gbc);
        tfUsername = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfUsername, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Nama Lengkap:"), gbc);
        tfNamaLengkap = new JTextField(18);
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(tfNamaLengkap, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        panel.add(new JLabel("Password:"), gbc);
        pfPassword = new JPasswordField(12);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(pfPassword, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Role:"), gbc);
        cbRole = new JComboBox<>(new String[]{"ADMIN", "OPERATOR"});
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(cbRole, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        JLabel lblHint = new JLabel("Saat edit, kosongkan password jika tidak ingin mengubah password.");
        lblHint.setForeground(new Color(90, 90, 90));
        panel.add(lblHint, gbc);

        gbc.gridy = 3; gbc.gridwidth = 2;
        lblMode = new JLabel("Mode: Tambah User Baru");
        lblMode.setFont(new Font("Arial", Font.BOLD, 12));
        lblMode.setForeground(MODE_ADD_COLOR);
        panel.add(lblMode, gbc);

        gbc.gridx = 2; gbc.gridwidth = 2;
        lblSelectedUser = new JLabel("User terpilih: -");
        lblSelectedUser.setHorizontalAlignment(SwingConstants.RIGHT);
        lblSelectedUser.setForeground(new Color(90, 90, 90));
        panel.add(lblSelectedUser, gbc);

        return panel;
    }

    private JPanel createToolbarPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240, 240, 240));

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actionPanel.setBackground(new Color(240, 240, 240));

        btnAdd = new JButton("Tambah");
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.addActionListener(e -> handleAdd());

        btnEdit = new JButton("Edit");
        btnEdit.setBackground(new Color(52, 152, 219));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.addActionListener(e -> handleEdit());

        btnDelete = new JButton("Hapus");
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setToolTipText("Pilih user terlebih dahulu untuk menghapus data.");
        btnDelete.addActionListener(e -> handleDelete());

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(155, 89, 182));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> {
            loadData();
            setFormModeAdd();
        });

        btnClear = new JButton("Bersihkan Form");
        btnClear.setBackground(new Color(127, 140, 141));
        btnClear.setForeground(Color.WHITE);
        btnClear.addActionListener(e -> setFormModeAdd());

        actionPanel.add(btnAdd);
        actionPanel.add(btnEdit);
        actionPanel.add(btnDelete);
        actionPanel.add(btnRefresh);
        actionPanel.add(btnClear);

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 10));
        infoPanel.setBackground(new Color(240, 240, 240));

        infoPanel.add(new JLabel("Cari:"));
        tfSearch = new JTextField(18);
        tfSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                applyFilter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                applyFilter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                applyFilter();
            }
        });
        infoPanel.add(tfSearch);

        lblSummary = new JLabel("Total: 0");
        lblSummary.setFont(new Font("Arial", Font.BOLD, 12));
        infoPanel.add(lblSummary);

        panel.add(actionPanel, BorderLayout.WEST);
        panel.add(infoPanel, BorderLayout.EAST);
        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Daftar User"));

        tableData = new JTable();
        tableData.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tableData.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableData.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        panel.add(new JScrollPane(tableData), BorderLayout.CENTER);
        return panel;
    }

    private void loadData() {
        List<User> list = UserDAO.getAll();
        Object[][] data = new Object[list.size()][5];
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");

        int i = 0;
        for (User u : list) {
            data[i][0] = u.getId();
            data[i][1] = u.getUsername();
            data[i][2] = u.getNamaLengkap();
            data[i][3] = u.getRole();
            data[i][4] = u.getCreatedAt() != null ? sdf.format(u.getCreatedAt()) : "-";
            i++;
        }

        DefaultTableModel model = new DefaultTableModel(
                data,
                new String[]{"ID", "Username", "Nama Lengkap", "Role", "Dibuat"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableData.setModel(model);
        rowSorter = new TableRowSorter<>(model);
        tableData.setRowSorter(rowSorter);

        applyFilter();
        updateSummaryLabel();
    }

    private void handleAdd() {
        if (!validateFormForCreate()) {
            return;
        }

        String username = tfUsername.getText().trim();
        if (UserDAO.getByUsername(username) != null) {
            JOptionPane.showMessageDialog(this, "Username sudah terdaftar.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String plainPassword = new String(pfPassword.getPassword());
        User user = new User(
                username,
                PasswordUtil.hashPassword(plainPassword),
                cbRole.getSelectedItem().toString(),
                tfNamaLengkap.getText().trim()
        );

        if (UserDAO.create(user)) {
            JOptionPane.showMessageDialog(this, "User berhasil ditambahkan!");
            setFormModeAdd();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan user.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleEdit() {
        if (selectedUserId == null) {
            JOptionPane.showMessageDialog(this, "Pilih user yang akan diedit.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (!validateFormForUpdate()) {
            return;
        }

        User user = UserDAO.getById(selectedUserId);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Data user tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String newUsername = tfUsername.getText().trim();
        User existingByUsername = UserDAO.getByUsername(newUsername);
        if (existingByUsername != null && existingByUsername.getId() != user.getId()) {
            JOptionPane.showMessageDialog(this, "Username sudah digunakan user lain.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        user.setUsername(newUsername);
        user.setNamaLengkap(tfNamaLengkap.getText().trim());
        user.setRole(cbRole.getSelectedItem().toString());

        String plainPassword = new String(pfPassword.getPassword());
        if (!plainPassword.trim().isEmpty()) {
            user.setPasswordHash(PasswordUtil.hashPassword(plainPassword));
        }

        if (UserDAO.update(user)) {
            JOptionPane.showMessageDialog(this, "User berhasil diperbarui!");
            setFormModeAdd();
            loadData();
        }
    }

    private void handleDelete() {
        if (selectedUserId == null) {
            JOptionPane.showMessageDialog(this, "Pilih user yang akan dihapus.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int currentUserId = SessionManager.getInstance().getCurrentUserId();
        if (selectedUserId == currentUserId) {
            JOptionPane.showMessageDialog(this, "User yang sedang login tidak boleh dihapus.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus user '" + tfUsername.getText().trim() + "'?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (UserDAO.delete(selectedUserId)) {
                JOptionPane.showMessageDialog(this, "User berhasil dihapus!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private boolean validateFormForCreate() {
        if (tfUsername.getText().trim().isEmpty()
                || tfNamaLengkap.getText().trim().isEmpty()
                || new String(pfPassword.getPassword()).trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username, nama lengkap, dan password wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean validateFormForUpdate() {
        if (tfUsername.getText().trim().isEmpty() || tfNamaLengkap.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan nama lengkap wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void clearForm() {
        tfUsername.setText("");
        tfNamaLengkap.setText("");
        pfPassword.setText("");
        cbRole.setSelectedIndex(0);
    }

    private void setFormModeAdd() {
        selectedUserId = null;
        clearForm();
        tableData.clearSelection();

        btnAdd.setEnabled(true);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnDelete.setToolTipText("Pilih user terlebih dahulu untuk menghapus data.");
        lblMode.setText("Mode: Tambah User Baru");
        lblMode.setForeground(MODE_ADD_COLOR);
        lblSelectedUser.setText("User terpilih: -");
    }

    private void fillFormFromSelectedRow() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }

        int modelRow = tableData.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();

        selectedUserId = Integer.parseInt(model.getValueAt(modelRow, 0).toString());
        tfUsername.setText(model.getValueAt(modelRow, 1).toString());
        tfNamaLengkap.setText(model.getValueAt(modelRow, 2).toString());
        cbRole.setSelectedItem(model.getValueAt(modelRow, 3).toString());
        pfPassword.setText("");

        setFormModeEdit();
    }

    private void setFormModeEdit() {
        btnAdd.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        btnDelete.setToolTipText("Hapus user yang sedang dipilih.");
        lblMode.setText("Mode: Edit User");
        lblMode.setForeground(MODE_EDIT_COLOR);
        lblSelectedUser.setText("User terpilih: " + tfUsername.getText().trim());
    }

    private void initKeyboardShortcuts() {
        InputMap inputMap = getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        ActionMap actionMap = getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("ENTER"), "save-user");
        actionMap.put("save-user", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (btnEdit.isEnabled()) {
                    handleEdit();
                } else if (btnAdd.isEnabled()) {
                    handleAdd();
                }
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "clear-form");
        actionMap.put("clear-form", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                setFormModeAdd();
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("control F"), "focus-search");
        actionMap.put("focus-search", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                tfSearch.requestFocusInWindow();
                tfSearch.selectAll();
            }
        });
    }

    private void applyFilter() {
        if (rowSorter == null) {
            return;
        }

        String keyword = tfSearch != null ? tfSearch.getText().trim() : "";
        if (keyword.isEmpty()) {
            rowSorter.setRowFilter(null);
        } else {
            rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(keyword)));
        }
        updateSummaryLabel();
    }

    private void updateSummaryLabel() {
        int total = tableData.getModel().getRowCount();
        int tampil = tableData.getRowCount();
        lblSummary.setText("Total: " + total + " | Tampil: " + tampil);
    }
}
