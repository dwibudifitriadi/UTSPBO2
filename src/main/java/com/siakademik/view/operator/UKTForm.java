package com.siakademik.view.operator;

import com.siakademik.dao.MahasiswaDAO;
import com.siakademik.dao.PembayaranUKTDAO;
import com.siakademik.model.Mahasiswa;
import com.siakademik.model.PembayaranUKT;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Form Pembayaran UKT (Operator)
 */
public class UKTForm extends JPanel {
    private JTable tableData;
    private JTextField tfTahunAkademik;
    private JSpinner spSemester;

    public UKTForm() {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(createFilterPanel(), BorderLayout.NORTH);
        add(createActionPanel(), BorderLayout.CENTER);
        add(createTablePanel(), BorderLayout.SOUTH);

        loadData();
    }

    private JPanel createFilterPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Filter Periode UKT"));

        panel.add(new JLabel("Semester:"));
        spSemester = new JSpinner(new SpinnerNumberModel(1, 1, 14, 1));
        panel.add(spSemester);

        panel.add(new JLabel("Tahun Akademik:"));
        tfTahunAkademik = new JTextField(10);
        tfTahunAkademik.setText("2025/2026");
        panel.add(tfTahunAkademik);

        JButton btnLoad = new JButton("Tampilkan");
        btnLoad.addActionListener(e -> loadData());
        panel.add(btnLoad);

        return panel;
    }

    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(new Color(240, 240, 240));

        JButton btnSetLunas = new JButton("Set LUNAS");
        btnSetLunas.setBackground(new Color(46, 204, 113));
        btnSetLunas.setForeground(Color.WHITE);
        btnSetLunas.addActionListener(e -> updateStatus(true));

        JButton btnSetBelum = new JButton("Set BELUM LUNAS");
        btnSetBelum.setBackground(new Color(231, 76, 60));
        btnSetBelum.setForeground(Color.WHITE);
        btnSetBelum.addActionListener(e -> updateStatus(false));

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(52, 152, 219));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.addActionListener(e -> loadData());

        panel.add(btnSetLunas);
        panel.add(btnSetBelum);
        panel.add(btnRefresh);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Status Pembayaran UKT Mahasiswa"));

        String[] columns = {"NIM", "Nama", "Semester", "Tahun Akademik", "Status UKT", "Tanggal Bayar"};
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

    private void loadData() {
        int semester = (Integer) spSemester.getValue();
        String tahunAkademik = tfTahunAkademik.getText().trim();

        if (!tahunAkademik.matches("^[0-9]{4}/[0-9]{4}$")) {
            JOptionPane.showMessageDialog(this,
                    "Format tahun akademik harus yyyy/yyyy (contoh: 2025/2026).",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Mahasiswa> mahasiswaList = MahasiswaDAO.getAll();
        Object[][] data = new Object[mahasiswaList.size()][6];
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        int i = 0;
        for (Mahasiswa m : mahasiswaList) {
            PembayaranUKT p = PembayaranUKTDAO.getByNimAndSemester(m.getNim(), semester, tahunAkademik);
            boolean lunas = p != null && p.isStatusLunas();

            data[i][0] = m.getNim();
            data[i][1] = m.getNama();
            data[i][2] = semester;
            data[i][3] = tahunAkademik;
            data[i][4] = lunas ? "LUNAS" : "BELUM LUNAS";
            data[i][5] = (p != null && p.getTanggalBayar() != null) ? sdf.format(p.getTanggalBayar()) : "-";
            i++;
        }

        tableData.setModel(new DefaultTableModel(data,
                new String[]{"NIM", "Nama", "Semester", "Tahun Akademik", "Status UKT", "Tanggal Bayar"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
    }

    private void updateStatus(boolean statusLunas) {
        int selectedRow = tableData.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih mahasiswa terlebih dahulu.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String nim = tableData.getValueAt(selectedRow, 0).toString();
        int semester = Integer.parseInt(tableData.getValueAt(selectedRow, 2).toString());
        String tahunAkademik = tableData.getValueAt(selectedRow, 3).toString();

        if (PembayaranUKTDAO.upsertStatus(nim, semester, tahunAkademik, statusLunas)) {
            JOptionPane.showMessageDialog(this,
                    "Status UKT berhasil diubah menjadi " + (statusLunas ? "LUNAS" : "BELUM LUNAS") + ".");
            loadData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah status UKT.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

