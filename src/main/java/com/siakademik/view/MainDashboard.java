package com.siakademik.view;

import com.siakademik.controller.LoginController;
import com.siakademik.dao.DosenDAO;
import com.siakademik.dao.DosenPengampuDAO;
import com.siakademik.dao.MahasiswaDAO;
import com.siakademik.dao.MatakuliahDAO;
import com.siakademik.dao.PembayaranUKTDAO;
import com.siakademik.dao.ProdiDAO;
import com.siakademik.dao.UserDAO;
import com.siakademik.model.PembayaranUKT;
import com.siakademik.model.User;
import com.siakademik.view.admin.*;
import com.siakademik.view.operator.*;
import com.siakademik.view.shared.*;
import com.siakademik.utils.AppIconFactory;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Main Dashboard - Tampilan utama setelah login
 */
public class MainDashboard extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private JLabel lblUserInfo;

    public MainDashboard() {
        currentUser = LoginController.getCurrentUser();

        setTitle("SIAcademic - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Main container
        JPanel mainContainer = new JPanel(new BorderLayout());

        // Top bar with user info
        JPanel topBar = createTopBar();
        mainContainer.add(topBar, BorderLayout.NORTH);

        // Left sidebar with menu
        JPanel sidebar = createSidebar();
        mainContainer.add(sidebar, BorderLayout.WEST);

        // Content panel
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 245, 245));
        contentPanel.add(createWelcomePanel(), BorderLayout.CENTER);
        mainContainer.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainContainer);
    }

    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(41, 128, 185));
        topBar.setPreferredSize(new Dimension(1000, 60));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel lblTitle = new JLabel("SIAcademic System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightPanel.setOpaque(false);

        lblUserInfo = new JLabel("Logged in as: " + currentUser.getNamaLengkap() + " (" + currentUser.getRole() + ")");
        lblUserInfo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUserInfo.setForeground(Color.WHITE);

        JButton btnChangePassword = new JButton("Ganti Password", AppIconFactory.password());
        btnChangePassword.setHorizontalAlignment(SwingConstants.LEFT);
        btnChangePassword.setIconTextGap(8);
        btnChangePassword.addActionListener(e -> openChangePasswordDialog());

        JButton btnLogout = new JButton("Logout", AppIconFactory.logout());
        btnLogout.setHorizontalAlignment(SwingConstants.LEFT);
        btnLogout.setIconTextGap(8);
        btnLogout.setBackground(new Color(231, 76, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.addActionListener(e -> handleLogout());

        rightPanel.add(lblUserInfo);
        rightPanel.add(btnChangePassword);
        rightPanel.add(btnLogout);

        topBar.add(lblTitle, BorderLayout.WEST);
        topBar.add(rightPanel, BorderLayout.EAST);

        return topBar;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setPreferredSize(new Dimension(200, 700));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Dashboard button
        JButton btnDashboard = createMenuButton("Dashboard", AppIconFactory.dashboard());
        btnDashboard.addActionListener(e -> showDashboard());
        sidebar.add(btnDashboard);

        sidebar.add(Box.createVerticalStrut(10));

        if ("ADMIN".equals(currentUser.getRole())) {
            // Admin menu
            JLabel lblAdmin = new JLabel("Menu Admin");
            lblAdmin.setForeground(new Color(189, 195, 199));
            lblAdmin.setFont(new Font("Arial", Font.BOLD, 12));
            sidebar.add(lblAdmin);

            JButton btnMahasiswa = createMenuButton("Data Mahasiswa", AppIconFactory.mahasiswa());
            btnMahasiswa.addActionListener(e -> openMahasiswaForm());
            sidebar.add(btnMahasiswa);

            JButton btnDosen = createMenuButton("Data Dosen", AppIconFactory.dosen());
            btnDosen.addActionListener(e -> openDosenForm());
            sidebar.add(btnDosen);

            JButton btnMatakuliah = createMenuButton("Data Matakuliah", AppIconFactory.matakuliah());
            btnMatakuliah.addActionListener(e -> openMatakuliahForm());
            sidebar.add(btnMatakuliah);

            JButton btnPengampu = createMenuButton("Pengampu & Bobot", AppIconFactory.pengampu());
            btnPengampu.addActionListener(e -> openPengampuForm());
            sidebar.add(btnPengampu);

            JButton btnProdi = createMenuButton("Data Prodi", AppIconFactory.prodi());
            btnProdi.addActionListener(e -> openProdiForm());
            sidebar.add(btnProdi);

            JButton btnUser = createMenuButton("Manajemen User", AppIconFactory.user());
            btnUser.addActionListener(e -> openUserManagementForm());
            sidebar.add(btnUser);

        } else if ("OPERATOR".equals(currentUser.getRole())) {
            // Operator menu
            JLabel lblOperator = new JLabel("Menu Operator");
            lblOperator.setForeground(new Color(189, 195, 199));
            lblOperator.setFont(new Font("Arial", Font.BOLD, 12));
            sidebar.add(lblOperator);

            JButton btnKRS = createMenuButton("KRS", AppIconFactory.krs());
            btnKRS.addActionListener(e -> openKRSForm());
            sidebar.add(btnKRS);

            JButton btnNilai = createMenuButton("Nilai", AppIconFactory.nilai());
            btnNilai.addActionListener(e -> openNilaiForm());
            sidebar.add(btnNilai);

            JButton btnPengampu = createMenuButton("Pengampu & Bobot", AppIconFactory.pengampu());
            btnPengampu.addActionListener(e -> openPengampuForm());
            sidebar.add(btnPengampu);

            JButton btnUKT = createMenuButton("Pembayaran UKT", AppIconFactory.ukt());
            btnUKT.addActionListener(e -> openUKTForm());
            sidebar.add(btnUKT);
        }

        sidebar.add(Box.createVerticalGlue());
        sidebar.add(Box.createVerticalStrut(20));

        JLabel lblInfo = new JLabel("Version 1.0");
        lblInfo.setForeground(new Color(149, 165, 166));
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 10));
        sidebar.add(lblInfo);

        return sidebar;
    }

    private JButton createMenuButton(String text, Icon icon) {
        JButton btn = new JButton(text, icon);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        btn.setFont(new Font("Arial", Font.PLAIN, 12));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(10);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 73, 94));
            }
        });
        return btn;
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel lblWelcome = new JLabel("Selamat Datang!");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 36));
        lblWelcome.setForeground(new Color(41, 128, 185));
        centerPanel.add(lblWelcome, gbc);

        gbc.gridy++;
        JLabel lblInfo = new JLabel("Anda login sebagai: " + currentUser.getNamaLengkap());
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 16));
        centerPanel.add(lblInfo, gbc);

        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(createStatisticsPanel(), BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createStatisticsPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        JLabel lblStatsTitle = new JLabel("Statistik Ringkas");
        lblStatsTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblStatsTitle.setForeground(new Color(44, 62, 80));
        lblStatsTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        wrapper.add(lblStatsTitle, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel(new GridLayout(0, 3, 12, 12));
        cardsPanel.setOpaque(false);

        for (Map.Entry<String, Integer> entry : getDashboardStats().entrySet()) {
            cardsPanel.add(createStatCard(entry.getKey(), entry.getValue()));
        }

        wrapper.add(cardsPanel, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel createStatCard(String label, int value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel lblValue = new JLabel(String.valueOf(value));
        lblValue.setFont(new Font("Arial", Font.BOLD, 24));
        lblValue.setForeground(new Color(41, 128, 185));

        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        lblLabel.setForeground(new Color(90, 90, 90));

        card.add(lblValue, BorderLayout.CENTER);
        card.add(lblLabel, BorderLayout.SOUTH);
        return card;
    }

    private Map<String, Integer> getDashboardStats() {
        Map<String, Integer> stats = new LinkedHashMap<>();

        if ("ADMIN".equals(currentUser.getRole())) {
            stats.put("Total Mahasiswa", safeCountMahasiswa());
            stats.put("Total Dosen", safeCountDosen());
            stats.put("Total Matakuliah", safeCountMatakuliah());
            stats.put("Total Prodi", safeCountProdi());
            stats.put("Total User", safeCountUser());
            stats.put("Relasi Pengampu", safeCountPengampu());
        } else {
            List<PembayaranUKT> listPembayaran = safeGetPembayaranUKT();
            int totalPembayaran = listPembayaran.size();
            int totalLunas = 0;

            for (PembayaranUKT pembayaran : listPembayaran) {
                if (pembayaran.isStatusLunas()) {
                    totalLunas++;
                }
            }

            stats.put("Total Mahasiswa", safeCountMahasiswa());
            stats.put("Total Matakuliah", safeCountMatakuliah());
            stats.put("Relasi Pengampu", safeCountPengampu());
            stats.put("Data Pembayaran UKT", totalPembayaran);
            stats.put("UKT Lunas", totalLunas);
            stats.put("UKT Belum Lunas", Math.max(0, totalPembayaran - totalLunas));
        }

        return stats;
    }

    private int safeCountMahasiswa() {
        try {
            return MahasiswaDAO.getAll().size();
        } catch (Exception e) {
            return 0;
        }
    }

    private int safeCountDosen() {
        try {
            return DosenDAO.getAll().size();
        } catch (Exception e) {
            return 0;
        }
    }

    private int safeCountMatakuliah() {
        try {
            return MatakuliahDAO.getAll().size();
        } catch (Exception e) {
            return 0;
        }
    }

    private int safeCountProdi() {
        try {
            return ProdiDAO.getAll().size();
        } catch (Exception e) {
            return 0;
        }
    }

    private int safeCountUser() {
        try {
            return UserDAO.getAll().size();
        } catch (Exception e) {
            return 0;
        }
    }

    private int safeCountPengampu() {
        try {
            return DosenPengampuDAO.getAll().size();
        } catch (Exception e) {
            return 0;
        }
    }

    private List<PembayaranUKT> safeGetPembayaranUKT() {
        try {
            return PembayaranUKTDAO.getAll();
        } catch (Exception e) {
            return java.util.Collections.emptyList();
        }
    }

    private void showDashboard() {
        contentPanel.removeAll();
        contentPanel.add(createWelcomePanel(), BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void openMahasiswaForm() {
        showFormInContent("Data Mahasiswa", new MahasiswaForm());
    }

    private void openDosenForm() {
        showFormInContent("Data Dosen", new DosenForm());
    }

    private void openMatakuliahForm() {
        showFormInContent("Data Matakuliah", new MatakuliahForm());
    }

    private void openProdiForm() {
        showFormInContent("Data Prodi", new ProdiForm());
    }

    private void openUserManagementForm() {
        showFormInContent("Manajemen User", new UserManagementForm());
    }

    private void openKRSForm() {
        showFormInContent("KRS", new KRSForm());
    }

    private void openNilaiForm() {
        showFormInContent("Nilai", new NilaiForm());
    }

    private void openUKTForm() {
        showFormInContent("Pembayaran UKT", new UKTForm());
    }

    private void openPengampuForm() {
        showFormInContent("Pengampu Dosen & Bobot Nilai", new PengampuForm());
    }

    private void showFormInContent(String title, JPanel form) {
        contentPanel.removeAll();

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(245, 245, 245));
        wrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        wrapper.add(lblTitle, BorderLayout.NORTH);
        wrapper.add(form, BorderLayout.CENTER);

        contentPanel.add(wrapper, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void openChangePasswordDialog() {
        new ChangePasswordDialog(this).setVisible(true);
    }

    private void handleLogout() {
        int result = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin logout?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            LoginController.logout();
            this.dispose();
            SwingUtilities.invokeLater(() -> {
                LoginFrame frame = new LoginFrame();
                frame.setVisible(true);
            });
        }
    }
}

