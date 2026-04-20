package com.siakademik.view.admin;

import com.siakademik.dao.DosenDAO;
import com.siakademik.dao.ProdiDAO;
import com.siakademik.model.Dosen;
import com.siakademik.model.Prodi;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

/**
 * Form untuk Master Prodi (Admin only)
 */
public class ProdiForm extends JPanel {
    private JTable tableData;
    private JTextField tfKodeProdi;
    private JTextField tfNamaProdi;
    private JTextField tfKodeKelas;
    private JTextField tfSearch;
    private JLabel lblSummary;

    private JComboBox<String> cbKodeDosenProdi;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;

    private TableRowSorter<DefaultTableModel> rowSorter;

    public ProdiForm() {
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
        panel.setBorder(BorderFactory.createTitledBorder("Form Program Studi"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panel.add(new JLabel("Kode Prodi:"), gbc);
        tfKodeProdi = new JTextField(10);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfKodeProdi, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Nama Prodi:"), gbc);
        tfNamaProdi = new JTextField(20);
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(tfNamaProdi, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        panel.add(new JLabel("Kode Kelas:"), gbc);
        tfKodeKelas = new JTextField(10);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfKodeKelas, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Ketua Prodi:"), gbc);
        cbKodeDosenProdi = new JComboBox<>();
        loadDosenList();
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(cbKodeDosenProdi, gbc);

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
            loadDosenList();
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
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Program Studi"));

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

    private void loadDosenList() {
        List<Dosen> dosenList = DosenDAO.getAll();
        cbKodeDosenProdi.removeAllItems();
        for (Dosen d : dosenList) {
            cbKodeDosenProdi.addItem(d.getKodeDosen() + " - " + d.getNamaDosen());
        }
    }

    private void loadData() {
        List<Prodi> list = ProdiDAO.getAll();
        Object[][] data = new Object[list.size()][4];

        int i = 0;
        for (Prodi p : list) {
            Dosen d = DosenDAO.getByKodeDosen(p.getKodeDosenProdi());
            data[i][0] = p.getKodeProdi();
            data[i][1] = p.getNamaProdi();
            data[i][2] = p.getKodeKelas();
            data[i][3] = d != null ? d.getNamaDosen() : p.getKodeDosenProdi();
            i++;
        }

        DefaultTableModel model = new DefaultTableModel(
                data,
                new String[]{"Kode Prodi", "Nama Prodi", "Kode Kelas", "Ketua Prodi"}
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

        String kodeProdi = tfKodeProdi.getText().trim();
        if (ProdiDAO.getByKodeProdi(kodeProdi) != null) {
            JOptionPane.showMessageDialog(this, "Kode prodi sudah terdaftar.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String kodeDosen = getSelectedKodeDosen();
        if (kodeDosen == null) {
            JOptionPane.showMessageDialog(this, "Ketua prodi harus dipilih.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Prodi p = new Prodi(
                kodeProdi,
                tfNamaProdi.getText().trim(),
                tfKodeKelas.getText().trim(),
                kodeDosen
        );

        if (ProdiDAO.create(p)) {
            JOptionPane.showMessageDialog(this, "Program studi berhasil ditambahkan!");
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
        String kodeProdi = model.getValueAt(modelRow, 0).toString();
        Prodi p = ProdiDAO.getByKodeProdi(kodeProdi);

        if (p != null) {
            String kodeDosen = getSelectedKodeDosen();
            if (kodeDosen == null) {
                JOptionPane.showMessageDialog(this, "Ketua prodi harus dipilih.", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }
            p.setNamaProdi(tfNamaProdi.getText().trim());
            p.setKodeKelas(tfKodeKelas.getText().trim());
            p.setKodeDosenProdi(kodeDosen);

            if (ProdiDAO.update(p)) {
                JOptionPane.showMessageDialog(this, "Program studi berhasil diperbarui!");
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
        String kodeProdi = model.getValueAt(modelRow, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (ProdiDAO.delete(kodeProdi)) {
                JOptionPane.showMessageDialog(this, "Program studi berhasil dihapus!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private boolean validateForm() {
        if (tfKodeProdi.getText().trim().isEmpty()
                || tfNamaProdi.getText().trim().isEmpty()
                || tfKodeKelas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void clearForm() {
        tfKodeProdi.setText("");
        tfNamaProdi.setText("");
        tfKodeKelas.setText("");
        if (cbKodeDosenProdi.getItemCount() > 0) {
            cbKodeDosenProdi.setSelectedIndex(0);
        }
    }

    private void setFormModeAdd() {
        clearForm();
        tableData.clearSelection();
        tfKodeProdi.setEditable(true);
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

        String kodeProdi = model.getValueAt(modelRow, 0).toString();
        Prodi p = ProdiDAO.getByKodeProdi(kodeProdi);
        if (p == null) {
            return;
        }

        tfKodeProdi.setText(p.getKodeProdi());
        tfNamaProdi.setText(p.getNamaProdi());
        tfKodeKelas.setText(p.getKodeKelas());
        selectDosenByKode(p.getKodeDosenProdi());

        tfKodeProdi.setEditable(false);
        btnAdd.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
    }

    private void selectDosenByKode(String kodeDosen) {
        if (kodeDosen == null) {
            return;
        }

        for (int i = 0; i < cbKodeDosenProdi.getItemCount(); i++) {
            String item = cbKodeDosenProdi.getItemAt(i);
            if (item != null && item.startsWith(kodeDosen + " - ")) {
                cbKodeDosenProdi.setSelectedIndex(i);
                break;
            }
        }
    }

    private String getSelectedKodeDosen() {
        Object selected = cbKodeDosenProdi.getSelectedItem();
        if (selected == null) {
            return null;
        }

        String text = selected.toString();
        String[] parts = text.split(" - ", 2);
        return parts.length > 0 ? parts[0] : null;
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
