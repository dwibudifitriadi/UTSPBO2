package com.siakademik.view.shared;

import com.siakademik.dao.DosenDAO;
import com.siakademik.dao.DosenPengampuDAO;
import com.siakademik.dao.MatakuliahDAO;
import com.siakademik.model.Dosen;
import com.siakademik.model.DosenPengampu;
import com.siakademik.model.Matakuliah;
import com.siakademik.utils.SessionManager;
import com.siakademik.utils.ValidationUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Form pengampu dosen-matakuliah + pengaturan bobot penilaian.
 * Dapat digunakan oleh ADMIN maupun OPERATOR.
 */
public class PengampuForm extends JPanel {
    private JTable tableData;
    private JComboBox<String> cbDosen;
    private JComboBox<String> cbMatakuliah;
    private JTextField tfTahunAkademik;
    private JTextField tfKelas;
    private JSpinner spAbsensi;
    private JSpinner spQuiz;
    private JSpinner spTugas;
    private JSpinner spUTS;
    private JSpinner spUAS;

    private Integer selectedId;

    public PengampuForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createButtonPanel(), BorderLayout.CENTER);
        add(createTablePanel(), BorderLayout.SOUTH);

        loadComboData();
        loadTableData();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Form Pengampu Dosen"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbDosen = new JComboBox<>();
        cbMatakuliah = new JComboBox<>();
        tfTahunAkademik = new JTextField(10);
        tfKelas = new JTextField(5);

        spAbsensi = new JSpinner(new SpinnerNumberModel(15.0, 0.0, 100.0, 1.0));
        spQuiz = new JSpinner(new SpinnerNumberModel(20.0, 0.0, 100.0, 1.0));
        spTugas = new JSpinner(new SpinnerNumberModel(25.0, 0.0, 100.0, 1.0));
        spUTS = new JSpinner(new SpinnerNumberModel(20.0, 0.0, 100.0, 1.0));
        spUAS = new JSpinner(new SpinnerNumberModel(20.0, 0.0, 100.0, 1.0));

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Dosen:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        panel.add(cbDosen, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Mata Kuliah:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 1.0;
        panel.add(cbMatakuliah, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Tahun Akademik:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        panel.add(tfTahunAkademik, gbc);

        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Kelas:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 1.0;
        panel.add(tfKelas, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Absensi (%):"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 1.0;
        panel.add(spAbsensi, gbc);

        gbc.gridx = 2; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Quiz (%):"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; gbc.weightx = 1.0;
        panel.add(spQuiz, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("Tugas (%):"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 1.0;
        panel.add(spTugas, gbc);

        gbc.gridx = 2; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("UTS (%):"), gbc);
        gbc.gridx = 3; gbc.gridy = 3; gbc.weightx = 1.0;
        panel.add(spUTS, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        panel.add(new JLabel("UAS (%):"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 1.0;
        panel.add(spUAS, gbc);

        gbc.gridx = 2; gbc.gridy = 4; gbc.gridwidth = 2;
        JLabel lblInfo = new JLabel("Default absensi 15%. Total bobot harus 100%.");
        lblInfo.setForeground(new Color(60, 60, 60));
        panel.add(lblInfo, gbc);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(new Color(240, 240, 240));

        JButton btnAdd = new JButton("Tambah Pengampu");
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.addActionListener(e -> handleAdd());

        JButton btnUpdate = new JButton("Update Bobot");
        btnUpdate.setBackground(new Color(52, 152, 219));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.addActionListener(e -> handleUpdateBobot());

        JButton btnDelete = new JButton("Hapus Pengampu");
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.addActionListener(e -> handleDelete());

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(155, 89, 182));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> {
            loadComboData();
            loadTableData();
        });

        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnRefresh);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Daftar Pengampu"));

        String[] columns = {
                "ID", "Kode Dosen", "Nama Dosen", "Kode MK", "Nama MK", "TA", "Kelas",
                "Absensi", "Quiz", "Tugas", "UTS", "UAS"
        };

        tableData = new JTable(new DefaultTableModel(new Object[0][columns.length], columns));
        tableData.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableData.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                handleTableSelection();
            }
        });

        panel.add(new JScrollPane(tableData), BorderLayout.CENTER);
        return panel;
    }

    private void loadComboData() {
        cbDosen.removeAllItems();
        cbMatakuliah.removeAllItems();

        List<Dosen> dosenList = DosenDAO.getAll();
        for (Dosen d : dosenList) {
            cbDosen.addItem(d.getKodeDosen() + " - " + d.getNamaDosen());
        }

        List<Matakuliah> mkList = MatakuliahDAO.getAll();
        for (Matakuliah mk : mkList) {
            cbMatakuliah.addItem(mk.getKodeMK() + " - " + mk.getNamaMK());
        }
    }

    private void loadTableData() {
        List<DosenPengampu> list = DosenPengampuDAO.getAll();
        String[] columns = {
                "ID", "Kode Dosen", "Nama Dosen", "Kode MK", "Nama MK", "TA", "Kelas",
                "Absensi", "Quiz", "Tugas", "UTS", "UAS"
        };

        Object[][] data = new Object[list.size()][columns.length];
        int i = 0;

        for (DosenPengampu p : list) {
            Dosen d = DosenDAO.getByKodeDosen(p.getKodeDosen());
            Matakuliah mk = MatakuliahDAO.getByKodeMK(p.getKodeMK());

            data[i][0] = p.getId();
            data[i][1] = p.getKodeDosen();
            data[i][2] = d != null ? d.getNamaDosen() : "-";
            data[i][3] = p.getKodeMK();
            data[i][4] = mk != null ? mk.getNamaMK() : "-";
            data[i][5] = p.getTahunAkademik();
            data[i][6] = p.getKelas();
            data[i][7] = p.getBobotAbsensi();
            data[i][8] = p.getBobotKuis();
            data[i][9] = p.getBobotTugas();
            data[i][10] = p.getBobotUTS();
            data[i][11] = p.getBobotUAS();
            i++;
        }

        tableData.setModel(new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
    }

    private void handleAdd() {
        if (!validateForm(true)) {
            return;
        }

        String kodeDosen = getSelectedKode(cbDosen);
        String kodeMK = getSelectedKode(cbMatakuliah);
        String tahunAkademik = tfTahunAkademik.getText().trim();
        String kelas = tfKelas.getText().trim().toUpperCase();

        if (DosenPengampuDAO.exists(kodeDosen, kodeMK, tahunAkademik, kelas)) {
            JOptionPane.showMessageDialog(this,
                    "Relasi dosen-matakuliah untuk tahun akademik dan kelas tersebut sudah ada.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DosenPengampu p = new DosenPengampu(kodeDosen, kodeMK, tahunAkademik, kelas,
                getSpinnerValue(spAbsensi), getSpinnerValue(spTugas), getSpinnerValue(spQuiz),
                getSpinnerValue(spUTS), getSpinnerValue(spUAS));

        int userId = SessionManager.getInstance().getCurrentUserId();
        p.setCreatedBy(userId > 0 ? userId : null);

        if (DosenPengampuDAO.create(p)) {
            JOptionPane.showMessageDialog(this, "Data pengampu berhasil ditambahkan.");
            clearForm();
            loadTableData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data pengampu.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleUpdateBobot() {
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Pilih data pengampu yang akan diupdate bobotnya.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        if (!validateForm(false)) {
            return;
        }

        DosenPengampu p = DosenPengampuDAO.getById(selectedId);
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Data pengampu tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        p.setBobotAbsensi(getSpinnerValue(spAbsensi));
        p.setBobotKuis(getSpinnerValue(spQuiz));
        p.setBobotTugas(getSpinnerValue(spTugas));
        p.setBobotUTS(getSpinnerValue(spUTS));
        p.setBobotUAS(getSpinnerValue(spUAS));

        if (DosenPengampuDAO.updateBobot(p)) {
            JOptionPane.showMessageDialog(this, "Bobot nilai pengampu berhasil diupdate.");
            loadTableData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengupdate bobot pengampu.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Pilih data pengampu yang akan dihapus.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus relasi pengampu ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (DosenPengampuDAO.delete(selectedId)) {
                JOptionPane.showMessageDialog(this, "Data pengampu berhasil dihapus.");
                clearForm();
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data pengampu.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void handleTableSelection() {
        int row = tableData.getSelectedRow();
        if (row == -1) {
            return;
        }

        selectedId = Integer.parseInt(tableData.getValueAt(row, 0).toString());

        String kodeDosen = tableData.getValueAt(row, 1).toString();
        String kodeMK = tableData.getValueAt(row, 3).toString();

        selectComboByKode(cbDosen, kodeDosen);
        selectComboByKode(cbMatakuliah, kodeMK);

        tfTahunAkademik.setText(tableData.getValueAt(row, 5).toString());
        tfKelas.setText(tableData.getValueAt(row, 6).toString());

        spAbsensi.setValue(Double.parseDouble(tableData.getValueAt(row, 7).toString()));
        spQuiz.setValue(Double.parseDouble(tableData.getValueAt(row, 8).toString()));
        spTugas.setValue(Double.parseDouble(tableData.getValueAt(row, 9).toString()));
        spUTS.setValue(Double.parseDouble(tableData.getValueAt(row, 10).toString()));
        spUAS.setValue(Double.parseDouble(tableData.getValueAt(row, 11).toString()));
    }

    private boolean validateForm(boolean includeMasterField) {
        if (includeMasterField) {
            if (cbDosen.getSelectedItem() == null || cbMatakuliah.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                        "Data dosen atau mata kuliah belum tersedia. Pastikan master data sudah ada.",
                        "Validasi", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            if (!ValidationUtil.isValidTahunAkademik(tfTahunAkademik.getText().trim())) {
                JOptionPane.showMessageDialog(this,
                        "Format tahun akademik harus yyyy/yyyy (contoh: 2025/2026).",
                        "Validasi", JOptionPane.WARNING_MESSAGE);
                return false;
            }

            if (!ValidationUtil.isNotEmpty(tfKelas.getText())) {
                JOptionPane.showMessageDialog(this, "Kelas harus diisi.", "Validasi", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        }

        double bobotAbsensi = getSpinnerValue(spAbsensi);
        double bobotQuiz = getSpinnerValue(spQuiz);
        double bobotTugas = getSpinnerValue(spTugas);
        double bobotUTS = getSpinnerValue(spUTS);
        double bobotUAS = getSpinnerValue(spUAS);

        if (!ValidationUtil.isValidKomposisiBobotPengampu(bobotAbsensi, bobotTugas, bobotQuiz, bobotUTS, bobotUAS)) {
            JOptionPane.showMessageDialog(this,
                    "Bobot tiap komponen harus 0-100 dan total harus tepat 100.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    private void clearForm() {
        selectedId = null;
        tableData.clearSelection();

        tfTahunAkademik.setText("");
        tfKelas.setText("");
        spAbsensi.setValue(15.0);
        spQuiz.setValue(20.0);
        spTugas.setValue(25.0);
        spUTS.setValue(20.0);
        spUAS.setValue(20.0);
    }

    private String getSelectedKode(JComboBox<String> comboBox) {
        Object selected = comboBox.getSelectedItem();
        if (selected == null) {
            return "";
        }
        return selected.toString().split(" - ")[0];
    }

    private void selectComboByKode(JComboBox<String> comboBox, String kode) {
        for (int i = 0; i < comboBox.getItemCount(); i++) {
            String item = comboBox.getItemAt(i);
            if (item.startsWith(kode + " - ")) {
                comboBox.setSelectedIndex(i);
                break;
            }
        }
    }

    private double getSpinnerValue(JSpinner spinner) {
        return ((Number) spinner.getValue()).doubleValue();
    }
}

