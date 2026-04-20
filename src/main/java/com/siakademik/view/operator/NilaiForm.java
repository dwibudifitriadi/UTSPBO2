package com.siakademik.view.operator;

import com.siakademik.dao.KRSDAO;
import com.siakademik.dao.NilaiDAO;
import com.siakademik.model.KRS;
import com.siakademik.model.Nilai;
import com.siakademik.utils.SessionManager;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

/**
 * Form untuk Input Nilai Mahasiswa (Operator only)
 */
public class NilaiForm extends JPanel {
    private JTable tableData;
    private JComboBox<KRSItem> cbKrs;
    private JComboBox<String> cbNilaiHuruf;
    private JTextField tfNim;
    private JTextField tfKodeMK;
    private JTextField tfSemester;
    private JTextField tfTahunAkademik;
    private JTextField tfSearch;
    private JLabel lblSummary;
    private JLabel lblMode;
    private JLabel lblBobot;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;

    private Integer selectedNilaiId;
    private Integer selectedKrsId;
    private TableRowSorter<DefaultTableModel> rowSorter;
    private boolean suppressKrsListener;

    public NilaiForm() {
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
        panel.setBorder(BorderFactory.createTitledBorder("Form Nilai Mahasiswa"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panel.add(new JLabel("KRS:"), gbc);
        cbKrs = new JComboBox<>();
        cbKrs.addActionListener(e -> {
            if (!suppressKrsListener) {
                applyKrsSelection();
            }
        });
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 0.8;
        panel.add(cbKrs, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0.2;
        panel.add(new JLabel("NIM:"), gbc);
        tfNim = new JTextField(12);
        tfNim.setEditable(false);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfNim, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Kode MK:"), gbc);
        tfKodeMK = new JTextField(16);
        tfKodeMK.setEditable(false);
        gbc.gridx = 3; gbc.weightx = 0.3;
        panel.add(tfKodeMK, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Semester:"), gbc);
        tfSemester = new JTextField(8);
        tfSemester.setEditable(false);
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(tfSemester, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Tahun Akademik:"), gbc);
        tfTahunAkademik = new JTextField(10);
        tfTahunAkademik.setEditable(false);
        gbc.gridx = 3; gbc.weightx = 0.3;
        panel.add(tfTahunAkademik, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.2;
        panel.add(new JLabel("Nilai Huruf:"), gbc);
        cbNilaiHuruf = new JComboBox<>(new String[]{"A", "B", "C", "D", "E"});
        cbNilaiHuruf.addActionListener(e -> updateBobotPreview());
        gbc.gridx = 1; gbc.weightx = 0.3;
        panel.add(cbNilaiHuruf, gbc);

        gbc.gridx = 2; gbc.weightx = 0.2;
        panel.add(new JLabel("Bobot:"), gbc);
        lblBobot = new JLabel("4.00");
        lblBobot.setFont(new Font("Arial", Font.BOLD, 12));
        lblBobot.setForeground(new Color(41, 128, 185));
        gbc.gridx = 3; gbc.weightx = 0.3;
        panel.add(lblBobot, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
        lblMode = new JLabel("Mode: Tambah Nilai");
        lblMode.setFont(new Font("Arial", Font.BOLD, 12));
        lblMode.setForeground(new Color(39, 174, 96));
        panel.add(lblMode, gbc);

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
        btnDelete.setToolTipText("Pilih data nilai terlebih dahulu untuk menghapus.");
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
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Nilai Mahasiswa"));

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
        List<Nilai> list = NilaiDAO.getAll();
        Object[][] data = new Object[list.size()][8];

        int i = 0;
        for (Nilai n : list) {
            data[i][0] = n.getId();
            data[i][1] = n.getKrsId();
            data[i][2] = n.getNim();
            data[i][3] = n.getKodeMK();
            data[i][4] = n.getSemester();
            data[i][5] = n.getTahunAkademik();
            data[i][6] = n.getNilaiHuruf();
            data[i][7] = String.format("%.2f", n.getBobot());
            i++;
        }

        DefaultTableModel model = new DefaultTableModel(
                data,
                new String[]{"ID", "KRS ID", "NIM", "Kode MK", "Semester", "Tahun", "Huruf", "Bobot"}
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

        KRS krs = getSelectedKrs();
        if (krs == null) {
            JOptionPane.showMessageDialog(this, "Data KRS tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (NilaiDAO.existsByKrsId(krs.getId())) {
            JOptionPane.showMessageDialog(this, "Nilai untuk KRS ini sudah ada. Silakan gunakan Edit.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nilaiHuruf = getSelectedHuruf();

        Nilai nilai = new Nilai();
        nilai.setKrsId(krs.getId());
        nilai.setNim(krs.getNim());
        nilai.setKodeMK(krs.getKodeMK());
        nilai.setPengampuId(krs.getPengampuId());
        nilai.setSemester(krs.getSemester());
        nilai.setTahunAkademik(krs.getTahunAkademik());
        nilai.setNilaiHuruf(nilaiHuruf);
        nilai.setBobot(Nilai.bobotFromNilaiHuruf(nilaiHuruf));
        nilai.setNilaiAkhir(Nilai.nilaiAkhirDariHuruf(nilaiHuruf));
        int currentUserId = SessionManager.getInstance().getCurrentUserId();
        nilai.setCreatedBy(currentUserId > 0 ? currentUserId : null);

        if (NilaiDAO.create(nilai)) {
            JOptionPane.showMessageDialog(this, "Nilai berhasil ditambahkan!");
            setFormModeAdd();
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan nilai.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleEdit() {
        if (selectedNilaiId == null) {
            JOptionPane.showMessageDialog(this, "Pilih data nilai yang akan diedit.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (!validateFormForUpdate()) {
            return;
        }

        Nilai nilai = NilaiDAO.getById(selectedNilaiId);
        if (nilai == null) {
            JOptionPane.showMessageDialog(this, "Data nilai tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nilaiHuruf = getSelectedHuruf();
        nilai.setNilaiHuruf(nilaiHuruf);
        nilai.setBobot(Nilai.bobotFromNilaiHuruf(nilaiHuruf));
        nilai.setNilaiAkhir(Nilai.nilaiAkhirDariHuruf(nilaiHuruf));

        if (NilaiDAO.update(nilai)) {
            JOptionPane.showMessageDialog(this, "Nilai berhasil diperbarui!");
            setFormModeAdd();
            loadData();
        }
    }

    private void handleDelete() {
        if (selectedNilaiId == null) {
            JOptionPane.showMessageDialog(this, "Pilih data nilai yang akan dihapus.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin menghapus nilai untuk " + tfNim.getText().trim() + " - " + tfKodeMK.getText().trim() + "?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (NilaiDAO.delete(selectedNilaiId)) {
                JOptionPane.showMessageDialog(this, "Nilai berhasil dihapus!");
                setFormModeAdd();
                loadData();
            }
        }
    }

    private boolean validateFormForCreate() {
        if (getSelectedKrs() == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih data KRS terlebih dahulu.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (getSelectedHuruf() == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih nilai huruf (A-E).", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    private boolean validateFormForUpdate() {
        if (selectedNilaiId == null) {
            JOptionPane.showMessageDialog(this, "Pilih data nilai yang akan diedit.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (getSelectedHuruf() == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih nilai huruf (A-E).", "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    private KRS getSelectedKrs() {
        KRSItem selectedItem = (KRSItem) cbKrs.getSelectedItem();
        if (selectedItem == null) {
            return null;
        }
        return KRSDAO.getById(selectedItem.id);
    }

    private String getSelectedHuruf() {
        Object selected = cbNilaiHuruf.getSelectedItem();
        return selected != null ? Nilai.normalizeNilaiHuruf(selected.toString()) : null;
    }

    private void updateBobotPreview() {
        String huruf = getSelectedHuruf();
        lblBobot.setText(String.format("%.2f", Nilai.bobotFromNilaiHuruf(huruf)));
    }

    private void loadKrsOptions(Integer includeKrsId) {
        suppressKrsListener = true;
        cbKrs.removeAllItems();

        List<KRS> list = KRSDAO.getAll();
        for (KRS krs : list) {
            boolean hasNilai = NilaiDAO.existsByKrsId(krs.getId());
            boolean isIncluded = includeKrsId != null && includeKrsId == krs.getId();
            if (!hasNilai || isIncluded) {
                cbKrs.addItem(new KRSItem(krs));
            }
        }

        if (cbKrs.getItemCount() > 0) {
            cbKrs.setSelectedIndex(0);
        }
        suppressKrsListener = false;
        applyKrsSelection();
    }

    private void applyKrsSelection() {
        KRSItem selectedItem = (KRSItem) cbKrs.getSelectedItem();
        if (selectedItem == null) {
            selectedKrsId = null;
            tfNim.setText("");
            tfKodeMK.setText("");
            tfSemester.setText("");
            tfTahunAkademik.setText("");
            return;
        }

        KRS krs = selectedItem.krs;
        selectedKrsId = krs.getId();
        tfNim.setText(krs.getNim());
        tfKodeMK.setText(krs.getKodeMK());
        tfSemester.setText(String.valueOf(krs.getSemester()));
        tfTahunAkademik.setText(krs.getTahunAkademik());
    }

    private void clearForm() {
        cbNilaiHuruf.setSelectedIndex(0);
        updateBobotPreview();
    }

    private void setFormModeAdd() {
        selectedNilaiId = null;
        loadKrsOptions(null);
        clearForm();
        applyKrsSelection();
        tableData.clearSelection();
        cbKrs.setEnabled(true);

        btnAdd.setEnabled(true);
        btnEdit.setEnabled(false);
        btnDelete.setEnabled(false);
        btnDelete.setToolTipText("Pilih data nilai terlebih dahulu untuk menghapus.");
        lblMode.setText("Mode: Tambah Nilai");
        lblMode.setForeground(new Color(39, 174, 96));
    }

    private void setFormModeEdit() {
        cbKrs.setEnabled(false);
        btnAdd.setEnabled(false);
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        btnDelete.setToolTipText("Hapus nilai yang sedang dipilih.");
        lblMode.setText("Mode: Edit Nilai");
        lblMode.setForeground(new Color(41, 128, 185));
    }

    private void fillFormFromSelectedRow() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }

        int modelRow = tableData.convertRowIndexToModel(selectedRow);
        DefaultTableModel model = (DefaultTableModel) tableData.getModel();

        selectedNilaiId = Integer.parseInt(model.getValueAt(modelRow, 0).toString());
        Nilai nilai = NilaiDAO.getById(selectedNilaiId);

        if (nilai == null) {
            return;
        }

        selectedKrsId = nilai.getKrsId();
        loadKrsOptions(selectedKrsId);
        selectKrsById(selectedKrsId);
        applyKrsSelection();

        cbNilaiHuruf.setSelectedItem(Nilai.normalizeNilaiHuruf(nilai.getNilaiHuruf()));
        updateBobotPreview();

        setFormModeEdit();
    }

    private void selectKrsById(Integer krsId) {
        if (krsId == null) {
            return;
        }

        suppressKrsListener = true;
        for (int i = 0; i < cbKrs.getItemCount(); i++) {
            KRSItem item = cbKrs.getItemAt(i);
            if (item != null && item.id == krsId) {
                cbKrs.setSelectedIndex(i);
                break;
            }
        }
        suppressKrsListener = false;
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

    private static class KRSItem {
        private final int id;
        private final KRS krs;

        private KRSItem(KRS krs) {
            this.krs = krs;
            this.id = krs.getId();
        }

        @Override
        public String toString() {
            return "KRS#" + krs.getId() + " - " + krs.getNim() + " - " + krs.getKodeMK() +
                    " (S" + krs.getSemester() + " " + krs.getTahunAkademik() + ")";
        }
    }
}
