package com.siakademik.view.operator;

import com.siakademik.dao.DosenDAO;
import com.siakademik.dao.DosenPengampuDAO;
import com.siakademik.dao.KRSDAO;
import com.siakademik.dao.MahasiswaDAO;
import com.siakademik.dao.MatakuliahDAO;
import com.siakademik.dao.PembayaranUKTDAO;
import com.siakademik.model.Dosen;
import com.siakademik.model.DosenPengampu;
import com.siakademik.model.KRS;
import com.siakademik.model.Mahasiswa;
import com.siakademik.model.Matakuliah;
import com.siakademik.utils.SessionManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Form KRS (Operator)
 */
public class KRSForm extends JPanel {
    private JTable tableData;
    private JComboBox<String> cbMahasiswa;
    private JComboBox<String> cbPengampu;
    private JTextField tfTahunAkademik;
    private JSpinner spSemester;
    private JCheckBox chkMengulang;

    private final List<DosenPengampu> pengampuCache = new ArrayList<>();

    public KRSForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(createFormPanel(), BorderLayout.NORTH);
        add(createActionPanel(), BorderLayout.CENTER);
        add(createTablePanel(), BorderLayout.SOUTH);

        loadMahasiswa();
        loadPengampuByTahunAkademik();
        loadData();
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Input KRS Mahasiswa"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbMahasiswa = new JComboBox<>();
        cbPengampu = new JComboBox<>();
        tfTahunAkademik = new JTextField("2025/2026", 10);
        spSemester = new JSpinner(new SpinnerNumberModel(1, 1, 14, 1));
        chkMengulang = new JCheckBox("Mengulang");

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Mahasiswa:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        panel.add(cbMahasiswa, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Semester:"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 0.3;
        panel.add(spSemester, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Tahun Akademik:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        panel.add(tfTahunAkademik, gbc);

        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 3; gbc.gridy = 1;
        panel.add(chkMengulang, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Pengampu (MK + Dosen):"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.gridwidth = 3; gbc.weightx = 1.0;
        panel.add(cbPengampu, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        JLabel lblInfo = new JLabel("KRS hanya bisa diinput jika UKT LUNAS. Batas maksimal 20 SKS per semester.");
        lblInfo.setForeground(new Color(60, 60, 60));
        panel.add(lblInfo, gbc);

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(new Color(240, 240, 240));

        JButton btnMuatPengampu = new JButton("Muat Pengampu");
        btnMuatPengampu.setBackground(new Color(52, 152, 219));
        btnMuatPengampu.setForeground(Color.WHITE);
        btnMuatPengampu.addActionListener(e -> {
            loadPengampuByTahunAkademik();
            loadData();
        });

        JButton btnAdd = new JButton("Tambah KRS");
        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.addActionListener(e -> handleAddKRS());

        JButton btnDelete = new JButton("Hapus KRS");
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.addActionListener(e -> handleDeleteKRS());

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(155, 89, 182));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> loadData());

        panel.add(btnMuatPengampu);
        panel.add(btnAdd);
        panel.add(btnDelete);
        panel.add(btnRefresh);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Daftar KRS Mahasiswa (Periode Dipilih)"));

        String[] columns = {"ID", "NIM", "Nama", "Kode MK", "Mata Kuliah", "SKS", "Pengampu ID", "UKT", "Mengulang"};
        tableData = new JTable(new DefaultTableModel(new Object[0][columns.length], columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        tableData.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(new JScrollPane(tableData), BorderLayout.CENTER);
        return panel;
    }

    private void loadMahasiswa() {
        cbMahasiswa.removeAllItems();
        List<Mahasiswa> list = MahasiswaDAO.getAll();
        for (Mahasiswa m : list) {
            cbMahasiswa.addItem(m.getNim() + " - " + m.getNama());
        }
    }

    private void loadPengampuByTahunAkademik() {
        cbPengampu.removeAllItems();
        pengampuCache.clear();

        String tahunAkademik = tfTahunAkademik.getText().trim();
        if (!tahunAkademik.matches("^[0-9]{4}/[0-9]{4}$")) {
            return;
        }

        List<DosenPengampu> list = DosenPengampuDAO.getByTahunAkademik(tahunAkademik);
        for (DosenPengampu p : list) {
            Matakuliah mk = MatakuliahDAO.getByKodeMK(p.getKodeMK());
            Dosen d = DosenDAO.getByKodeDosen(p.getKodeDosen());

            String mkNama = mk != null ? mk.getNamaMK() : p.getKodeMK();
            String dosenNama = d != null ? d.getNamaDosen() : p.getKodeDosen();
            int sks = mk != null ? mk.getSks() : 0;

            cbPengampu.addItem(String.format("%s - %s | %s | Kelas %s | %d SKS",
                    p.getKodeMK(), mkNama, dosenNama, p.getKelas(), sks));
            pengampuCache.add(p);
        }
    }

    private void loadData() {
        String nim = getSelectedNim();
        if (nim.isEmpty()) {
            tableData.setModel(new DefaultTableModel());
            return;
        }

        int semester = (Integer) spSemester.getValue();
        String tahunAkademik = tfTahunAkademik.getText().trim();
        List<KRS> list = KRSDAO.getByNim(nim);

        List<Object[]> rows = new ArrayList<>();
        for (KRS k : list) {
            if (k.getSemester() != semester || !tahunAkademik.equals(k.getTahunAkademik())) {
                continue;
            }

            Mahasiswa m = MahasiswaDAO.getByNim(k.getNim());
            Matakuliah mk = MatakuliahDAO.getByKodeMK(k.getKodeMK());
            String nama = m != null ? m.getNama() : "-";
            String namaMK = mk != null ? mk.getNamaMK() : "-";
            int sks = mk != null ? mk.getSks() : 0;

            rows.add(new Object[]{
                    k.getId(),
                    k.getNim(),
                    nama,
                    k.getKodeMK(),
                    namaMK,
                    sks,
                    k.getPengampuId(),
                    k.isUktLunas() ? "LUNAS" : "BELUM",
                    k.isMengulang() ? "YA" : "TIDAK"
            });
        }

        Object[][] data = rows.toArray(new Object[0][]);
        tableData.setModel(new DefaultTableModel(data,
                new String[]{"ID", "NIM", "Nama", "Kode MK", "Mata Kuliah", "SKS", "Pengampu ID", "UKT", "Mengulang"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
    }

    private void handleAddKRS() {
        String nim = getSelectedNim();
        if (nim.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih mahasiswa terlebih dahulu.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int semester = (Integer) spSemester.getValue();
        String tahunAkademik = tfTahunAkademik.getText().trim();
        if (!tahunAkademik.matches("^[0-9]{4}/[0-9]{4}$")) {
            JOptionPane.showMessageDialog(this,
                    "Format tahun akademik harus yyyy/yyyy (contoh: 2025/2026).",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int selectedPengampuIndex = cbPengampu.getSelectedIndex();
        if (selectedPengampuIndex < 0 || selectedPengampuIndex >= pengampuCache.size()) {
            JOptionPane.showMessageDialog(this, "Pilih data pengampu terlebih dahulu.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DosenPengampu pengampu = pengampuCache.get(selectedPengampuIndex);

        // Aturan 1: UKT wajib lunas sebelum KRS.
        if (!PembayaranUKTDAO.isLunas(nim, semester, tahunAkademik)) {
            JOptionPane.showMessageDialog(this,
                    "UKT mahasiswa belum lunas. Operator harus set UKT menjadi LUNAS terlebih dahulu.",
                    "Validasi UKT", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Hindari pengambilan MK ganda pada periode yang sama.
        if (KRSDAO.existsByNimKodeMKSemester(nim, pengampu.getKodeMK(), semester, tahunAkademik)) {
            JOptionPane.showMessageDialog(this,
                    "Mata kuliah ini sudah diambil pada semester dan tahun akademik yang sama.",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Matakuliah mk = MatakuliahDAO.getByKodeMK(pengampu.getKodeMK());
        if (mk == null) {
            JOptionPane.showMessageDialog(this, "Data mata kuliah tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Aturan 2: total KRS maksimal 20 SKS per semester.
        int totalSaatIni = KRSDAO.getTotalSksByNimSemesterTahun(nim, semester, tahunAkademik);
        int totalSetelahTambah = totalSaatIni + mk.getSks();
        if (totalSetelahTambah > 20) {
            JOptionPane.showMessageDialog(this,
                    "KRS ditolak. Total SKS akan menjadi " + totalSetelahTambah + " (maksimal 20 SKS).",
                    "Validasi Batas SKS", JOptionPane.WARNING_MESSAGE);
            return;
        }

        KRS krs = new KRS(nim, pengampu.getKodeMK(), pengampu.getId(), semester, tahunAkademik);
        krs.setMengulang(chkMengulang.isSelected());
        krs.setUktLunas(true);
        krs.setAccDosenWali(false);
        krs.setAccDosenProdi(false);

        int userId = SessionManager.getInstance().getCurrentUserId();
        krs.setCreatedBy(userId > 0 ? userId : null);

        if (KRSDAO.create(krs)) {
            JOptionPane.showMessageDialog(this,
                    "KRS berhasil ditambahkan. Total SKS saat ini: " + totalSetelahTambah + "/20.");
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan KRS.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDeleteKRS() {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data KRS yang akan dihapus.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int id = Integer.parseInt(tableData.getValueAt(selectedRow, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus KRS ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (KRSDAO.delete(id)) {
                JOptionPane.showMessageDialog(this, "KRS berhasil dihapus.");
                loadData();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus KRS.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private String getSelectedNim() {
        Object selected = cbMahasiswa.getSelectedItem();
        if (selected == null) {
            return "";
        }
        return selected.toString().split(" - ")[0];
    }
}
