package com.siakademik.view.admin;

import com.siakademik.dao.DosenDAO;
import com.siakademik.model.Dosen;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

/**
 * Form untuk Master Dosen (Admin only)
 */
public class DosenForm extends JPanel {
    private JTable tableData;
    private JTextField tfKodeDosen;
    private JTextField tfNamaDosen;
    private JTextField tfKeahlian;
    private JTextField tfAlamat;
    private JTextField tfSearch;
    private JLabel lblSummary;

    private JComboBox<String> cbJabatan;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;

    private TableRowSorter<DefaultTableModel> rowSorter;

    public DosenForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createToolbarPanel(), BorderLayout.CENTER);
        add(createTablePanel(), BorderLayout.SOUTH);

        loadData();
        setFormModeAdd();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Form Dosen"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panel.add(new JLabel("Kode Dosen:"), gbc);
        tfKodeDosen = new JTextField(10);
        tfKodeDosen.setEditable(false);
        gbc.gridx = 1;
        panel.add(tfKodeDosen, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Nama Dosen:"), gbc);
        tfNamaDosen = new JTextField(15);
        gbc.gridx = 3;
        panel.add(tfNamaDosen, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Keahlian:"), gbc);
        tfKeahlian = new JTextField(15);
        gbc.gridx = 1;
        panel.add(tfKeahlian, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Jabatan:"), gbc);
        cbJabatan = new JComboBox<>(new String[]{"DOSEN", "DOSEN_WALI", "KAPRODI"});
        gbc.gridx = 3;
        panel.add(cbJabatan, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        panel.add(new JLabel("Alamat:"), gbc);
        gbc.gridy = 3;
        tfAlamat = new JTextField(50);
        panel.add(tfAlamat, gbc);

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
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Dosen"));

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
        List<Dosen> list = DosenDAO.getAll();
        Object[][] data = new Object[list.size()][5];

        int i = 0;
        for (Dosen d : list) {
            data[i][0] = d.getKodeDosen();
            data[i][1] = d.getNamaDosen();
            data[i][2] = d.getKeahlian();
            data[i][3] = d.getAlamat();
            data[i][4] = d.getJabatan();
            i++;
        }

        DefaultTableModel model = new DefaultTableModel(
                data,
                new String[]{"Kode Dosen", "Nama Dosen", "Keahlian", "Alamat", "Jabatan"}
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
        if (!validateForm()) {
            return;
        }

        List<Dosen> list = DosenDAO.getAll();
        int maxCode = 0;
        for (Dosen existing : list) {
            String kode = existing.getKodeDosen();
            if (kode != null && kode.startsWith("DSN") && kode.length() >= 6) {
                try {
                    int num = Integer.parseInt(kode.substring(3));
                    if (num > maxCode) {
                        maxCode = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        String kodeDosen = String.format("DSN%03d", maxCode + 1);

        Dosen d = new Dosen(
                kodeDosen,
                tfNamaDosen.getText().trim(),
                tfKeahlian.getText().trim(),
                tfAlamat.getText().trim(),
                cbJabatan.getSelectedItem().toString()
        );

        if (DosenDAO.create(d)) {
            JOptionPane.showMessageDialog(this, "Data dosen berhasil ditambahkan!");
            setFormModeAdd();
            loadData();
        }
    }

    private void handleEdit() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!");
            return;
        }

        if (!validateForm()) {
            return;
        }

        int modelRow = tableData.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();
        String kodeDosen = model.getValueAt(modelRow, 0).toString();
        Dosen d = DosenDAO.getByKodeDosen(kodeDosen);

        if (d != null) {
            d.setNamaDosen(tfNamaDosen.getText().trim());
            d.setKeahlian(tfKeahlian.getText().trim());
            d.setAlamat(tfAlamat.getText().trim());
            d.setJabatan(cbJabatan.getSelectedItem().toString());

            if (DosenDAO.update(d)) {
                JOptionPane.showMessageDialog(this, "Data dosen berhasil diperbarui!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private void handleDelete() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }

        int modelRow = tableData.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();
        String kodeDosen = model.getValueAt(modelRow, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (DosenDAO.delete(kodeDosen)) {
                JOptionPane.showMessageDialog(this, "Data dosen berhasil dihapus!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private boolean validateForm() {
        if (tfNamaDosen.getText().trim().isEmpty() || tfKeahlian.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan keahlian harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void clearForm() {
        tfKodeDosen.setText("");
        tfNamaDosen.setText("");
        tfKeahlian.setText("");
        tfAlamat.setText("");
        cbJabatan.setSelectedIndex(0);
    }

    private void setFormModeAdd() {
        clearForm();
        tableData.clearSelection();
        btnAdd.setEnabled(true);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
    }

    private void fillFormFromSelectedRow() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }

        int modelRow = tableData.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();

        tfKodeDosen.setText(model.getValueAt(modelRow, 0).toString());
        tfNamaDosen.setText(model.getValueAt(modelRow, 1).toString());
        tfKeahlian.setText(model.getValueAt(modelRow, 2).toString());
        tfAlamat.setText(model.getValueAt(modelRow, 3).toString());
        cbJabatan.setSelectedItem(model.getValueAt(modelRow, 4).toString());

        btnAdd.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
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
