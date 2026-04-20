package com.siakademik.view.admin;

import com.siakademik.dao.MatakuliahDAO;
import com.siakademik.dao.ProdiDAO;
import com.siakademik.model.Matakuliah;
import com.siakademik.model.Prodi;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

/**
 * Form untuk Master Matakuliah (Admin only)
 */
public class MatakuliahForm extends JPanel {
    private JTable tableData;
    private JTextField tfKodeMK;
    private JTextField tfNamaMK;
    private JTextField tfSks;
    private JTextField tfSemester;
    private JTextField tfSearch;
    private JLabel lblSummary;

    private JComboBox<ProdiItem> cbProdi;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;

    private TableRowSorter<DefaultTableModel> rowSorter;

    public MatakuliahForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createToolbarPanel(), BorderLayout.CENTER);
        add(createTablePanel(), BorderLayout.SOUTH);

        loadProdiOptions();
        loadData();
        setFormModeAdd();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Form Matakuliah"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panel.add(new JLabel("Kode MK:"), gbc);
        tfKodeMK = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfKodeMK, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Nama MK:"), gbc);
        tfNamaMK = new JTextField(20);
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(tfNamaMK, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        panel.add(new JLabel("SKS:"), gbc);
        tfSks = new JTextField(8);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfSks, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Semester:"), gbc);
        tfSemester = new JTextField(8);
        gbc.gridx = 3; gbc.weightx = 0.5;
        panel.add(tfSemester, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Prodi:"), gbc);
        cbProdi = new JComboBox<>();
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 0.8;
        panel.add(cbProdi, gbc);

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
            loadProdiOptions();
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
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Matakuliah"));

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

    private void loadProdiOptions() {
        cbProdi.removeAllItems();
        List<Prodi> list = ProdiDAO.getAll();

        for (Prodi p : list) {
            cbProdi.addItem(new ProdiItem(p.getKodeProdi(), p.getNamaProdi()));
        }
    }

    private void loadData() {
        List<Matakuliah> list = MatakuliahDAO.getAll();
        Object[][] data = new Object[list.size()][5];

        int i = 0;
        for (Matakuliah mk : list) {
            data[i][0] = mk.getKodeMK();
            data[i][1] = mk.getNamaMK();
            data[i][2] = mk.getSks();
            data[i][3] = mk.getSemester();
            data[i][4] = formatProdiLabel(mk.getKodeProdi());
            i++;
        }

        DefaultTableModel model = new DefaultTableModel(
                data,
                new String[]{"Kode MK", "Nama MK", "SKS", "Semester", "Prodi"}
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
        if (!validateForm(true)) {
            return;
        }

        String kodeMK = tfKodeMK.getText().trim().toUpperCase();
        if (MatakuliahDAO.getByKodeMK(kodeMK) != null) {
            JOptionPane.showMessageDialog(this, "Kode matakuliah sudah terdaftar.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ProdiItem selectedProdi = (ProdiItem) cbProdi.getSelectedItem();
        if (selectedProdi == null) {
            JOptionPane.showMessageDialog(this, "Data prodi belum tersedia.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Matakuliah mk = new Matakuliah(
                kodeMK,
                tfNamaMK.getText().trim(),
                Integer.parseInt(tfSks.getText().trim()),
                Integer.parseInt(tfSemester.getText().trim()),
                selectedProdi.getKodeProdi()
        );

        if (MatakuliahDAO.create(mk)) {
            JOptionPane.showMessageDialog(this, "Data matakuliah berhasil ditambahkan!");
            setFormModeAdd();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data matakuliah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleEdit() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!");
            return;
        }

        if (!validateForm(false)) {
            return;
        }

        int modelRow = tableData.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();
        String kodeMK = model.getValueAt(modelRow, 0).toString();
        Matakuliah mk = MatakuliahDAO.getByKodeMK(kodeMK);

        if (mk != null) {
            ProdiItem selectedProdi = (ProdiItem) cbProdi.getSelectedItem();
            if (selectedProdi == null) {
                JOptionPane.showMessageDialog(this, "Data prodi belum tersedia.", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            mk.setNamaMK(tfNamaMK.getText().trim());
            mk.setSks(Integer.parseInt(tfSks.getText().trim()));
            mk.setSemester(Integer.parseInt(tfSemester.getText().trim()));
            mk.setKodeProdi(selectedProdi.getKodeProdi());

            if (MatakuliahDAO.update(mk)) {
                JOptionPane.showMessageDialog(this, "Data matakuliah berhasil diperbarui!");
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
        String kodeMK = model.getValueAt(modelRow, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (MatakuliahDAO.delete(kodeMK)) {
                JOptionPane.showMessageDialog(this, "Data matakuliah berhasil dihapus!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private boolean validateForm(boolean isCreate) {
        if (isCreate && tfKodeMK.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode MK harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (tfNamaMK.getText().trim().isEmpty()
                || tfSks.getText().trim().isEmpty()
                || tfSemester.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama MK, SKS, dan semester harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        int sks;
        int semester;
        try {
            sks = Integer.parseInt(tfSks.getText().trim());
            semester = Integer.parseInt(tfSemester.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "SKS dan semester harus berupa angka.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (sks <= 0 || sks > 6) {
            JOptionPane.showMessageDialog(this, "SKS harus berada pada rentang 1 sampai 6.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (semester <= 0 || semester > 14) {
            JOptionPane.showMessageDialog(this, "Semester harus berada pada rentang 1 sampai 14.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    private void clearForm() {
        tfKodeMK.setText("");
        tfNamaMK.setText("");
        tfSks.setText("");
        tfSemester.setText("");
        if (cbProdi.getItemCount() > 0) {
            cbProdi.setSelectedIndex(0);
        }
    }

    private void setFormModeAdd() {
        clearForm();
        tableData.clearSelection();
        tfKodeMK.setEditable(true);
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
        String kodeMK = model.getValueAt(modelRow, 0).toString();

        Matakuliah mk = MatakuliahDAO.getByKodeMK(kodeMK);
        if (mk == null) {
            return;
        }

        tfKodeMK.setText(mk.getKodeMK());
        tfNamaMK.setText(mk.getNamaMK());
        tfSks.setText(String.valueOf(mk.getSks()));
        tfSemester.setText(String.valueOf(mk.getSemester()));
        selectProdiByKode(mk.getKodeProdi());

        tfKodeMK.setEditable(false);
        btnAdd.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
    }

    private void selectProdiByKode(String kodeProdi) {
        if (kodeProdi == null) {
            return;
        }

        for (int i = 0; i < cbProdi.getItemCount(); i++) {
            ProdiItem item = cbProdi.getItemAt(i);
            if (item != null && kodeProdi.equals(item.getKodeProdi())) {
                cbProdi.setSelectedIndex(i);
                break;
            }
        }
    }

    private String formatProdiLabel(String kodeProdi) {
        for (int i = 0; i < cbProdi.getItemCount(); i++) {
            ProdiItem item = cbProdi.getItemAt(i);
            if (item != null && kodeProdi.equals(item.getKodeProdi())) {
                return item.toString();
            }
        }
        return kodeProdi;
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

    private static class ProdiItem {
        private final String kodeProdi;
        private final String namaProdi;

        private ProdiItem(String kodeProdi, String namaProdi) {
            this.kodeProdi = kodeProdi;
            this.namaProdi = namaProdi;
        }

        public String getKodeProdi() {
            return kodeProdi;
        }

        @Override
        public String toString() {
            return kodeProdi + " - " + namaProdi;
        }
    }
}
