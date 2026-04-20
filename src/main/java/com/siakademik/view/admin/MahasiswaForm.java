package com.siakademik.view.admin;

import com.siakademik.dao.MahasiswaDAO;
import com.siakademik.dao.ProdiDAO;
import com.siakademik.model.Mahasiswa;
import com.siakademik.model.Prodi;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

/**
 * Form untuk Master Mahasiswa (Admin only)
 */
public class MahasiswaForm extends JPanel {
    private JTable tableData;
    private JTextField tfNim;
    private JTextField tfNama;
    private JTextField tfAlamat;
    private JTextField tfAngkatan;
    private JTextField tfSearch;
    private JLabel lblSummary;

    private JComboBox<String> cbJenisKelamin;
    private JComboBox<ProdiItem> cbProdi;
    private JComboBox<String> cbStatus;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;

    private TableRowSorter<DefaultTableModel> rowSorter;

    public MahasiswaForm() {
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
        panel.setBorder(BorderFactory.createTitledBorder("Form Mahasiswa"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.15;
        panel.add(new JLabel("NIM:"), gbc);
        tfNim = new JTextField(12);
        gbc.gridx = 1; gbc.weightx = 0.35;
        panel.add(tfNim, gbc);

        gbc.gridx = 2; gbc.weightx = 0.15;
        panel.add(new JLabel("Nama:"), gbc);
        tfNama = new JTextField(18);
        gbc.gridx = 3; gbc.weightx = 0.35;
        panel.add(tfNama, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.15;
        panel.add(new JLabel("Jenis Kelamin:"), gbc);
        cbJenisKelamin = new JComboBox<>(new String[]{"Laki-laki", "Perempuan"});
        gbc.gridx = 1; gbc.weightx = 0.35;
        panel.add(cbJenisKelamin, gbc);

        gbc.gridx = 2; gbc.weightx = 0.15;
        panel.add(new JLabel("Prodi:"), gbc);
        cbProdi = new JComboBox<>();
        gbc.gridx = 3; gbc.weightx = 0.35;
        panel.add(cbProdi, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.15;
        panel.add(new JLabel("Angkatan:"), gbc);
        tfAngkatan = new JTextField(10);
        gbc.gridx = 1; gbc.weightx = 0.35;
        panel.add(tfAngkatan, gbc);

        gbc.gridx = 2; gbc.weightx = 0.15;
        panel.add(new JLabel("Status:"), gbc);
        cbStatus = new JComboBox<>(new String[]{"AKTIF", "NONAKTIF"});
        gbc.gridx = 3; gbc.weightx = 0.35;
        panel.add(cbStatus, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        panel.add(new JLabel("Alamat:"), gbc);
        gbc.gridy = 4;
        tfAlamat = new JTextField(60);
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
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Mahasiswa"));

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
            cbProdi.addItem(new ProdiItem(p.getKodeProdi(), p.getNamaProdi(), p.getKodeKelas()));
        }
    }

    private void loadData() {
        List<Mahasiswa> list = MahasiswaDAO.getAll();
        Object[][] data = new Object[list.size()][7];

        int i = 0;
        for (Mahasiswa m : list) {
            data[i][0] = m.getNim();
            data[i][1] = m.getNama();
            data[i][2] = m.getJenisKelamin();
            data[i][3] = m.getAlamat();
            data[i][4] = m.getProdi();
            data[i][5] = m.getAngkatan();
            data[i][6] = m.getStatus();
            i++;
        }

        DefaultTableModel model = new DefaultTableModel(
                data,
                new String[]{"NIM", "Nama", "Jenis Kelamin", "Alamat", "Prodi", "Angkatan", "Status"}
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

        String nim = tfNim.getText().trim();
        if (MahasiswaDAO.getByNim(nim) != null) {
            JOptionPane.showMessageDialog(this, "NIM sudah terdaftar.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ProdiItem selectedProdi = (ProdiItem) cbProdi.getSelectedItem();
        if (selectedProdi == null) {
            JOptionPane.showMessageDialog(this, "Data prodi belum tersedia.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Mahasiswa m = new Mahasiswa(
                nim,
                tfNama.getText().trim(),
                cbJenisKelamin.getSelectedItem().toString(),
                tfAlamat.getText().trim(),
                selectedProdi.getNamaProdi(),
                selectedProdi.getKodeProdi(),
                selectedProdi.getKodeKelas(),
                "DSN001",
                Integer.parseInt(tfAngkatan.getText().trim()),
                cbStatus.getSelectedItem().toString()
        );

        if (MahasiswaDAO.create(m)) {
            JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil ditambahkan!");
            setFormModeAdd();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data mahasiswa!", "Error", JOptionPane.ERROR_MESSAGE);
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
        String nim = model.getValueAt(modelRow, 0).toString();
        Mahasiswa m = MahasiswaDAO.getByNim(nim);

        if (m != null) {
            ProdiItem selectedProdi = (ProdiItem) cbProdi.getSelectedItem();
            if (selectedProdi == null) {
                JOptionPane.showMessageDialog(this, "Data prodi belum tersedia.", "Validasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            m.setNama(tfNama.getText().trim());
            m.setJenisKelamin(cbJenisKelamin.getSelectedItem().toString());
            m.setAlamat(tfAlamat.getText().trim());
            m.setProdi(selectedProdi.getNamaProdi());
            m.setKodeProdi(selectedProdi.getKodeProdi());
            m.setKodeKelas(selectedProdi.getKodeKelas());
            m.setAngkatan(Integer.parseInt(tfAngkatan.getText().trim()));
            m.setStatus(cbStatus.getSelectedItem().toString());

            if (MahasiswaDAO.update(m)) {
                JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil diperbarui!");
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
        String nim = model.getValueAt(modelRow, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (MahasiswaDAO.delete(nim)) {
                JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil dihapus!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private boolean validateForm(boolean isCreate) {
        if (isCreate && tfNim.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIM harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (tfNama.getText().trim().isEmpty()
                || tfAlamat.getText().trim().isEmpty()
                || tfAngkatan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, alamat, dan angkatan harus diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try {
            Integer.parseInt(tfAngkatan.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    private void clearForm() {
        tfNim.setText("");
        tfNama.setText("");
        tfAlamat.setText("");
        tfAngkatan.setText("");
        cbJenisKelamin.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        if (cbProdi.getItemCount() > 0) {
            cbProdi.setSelectedIndex(0);
        }
    }

    private void setFormModeAdd() {
        clearForm();
        tableData.clearSelection();
        tfNim.setEditable(true);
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
        String nim = model.getValueAt(modelRow, 0).toString();

        Mahasiswa m = MahasiswaDAO.getByNim(nim);
        if (m == null) {
            return;
        }

        tfNim.setText(m.getNim());
        tfNama.setText(m.getNama());
        tfAlamat.setText(m.getAlamat());
        tfAngkatan.setText(String.valueOf(m.getAngkatan()));
        cbJenisKelamin.setSelectedItem(m.getJenisKelamin());
        cbStatus.setSelectedItem(m.getStatus());
        selectProdiByKode(m.getKodeProdi());

        tfNim.setEditable(false);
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
        private final String kodeKelas;

        private ProdiItem(String kodeProdi, String namaProdi, String kodeKelas) {
            this.kodeProdi = kodeProdi;
            this.namaProdi = namaProdi;
            this.kodeKelas = kodeKelas;
        }

        public String getKodeProdi() {
            return kodeProdi;
        }

        public String getNamaProdi() {
            return namaProdi;
        }

        public String getKodeKelas() {
            return kodeKelas;
        }

        @Override
        public String toString() {
            return kodeProdi + " - " + namaProdi;
        }
    }
}
