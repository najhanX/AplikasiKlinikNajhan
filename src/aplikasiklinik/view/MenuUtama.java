package aplikasiklinik.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MenuUtama extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private DashboardPanel dashboardPanel;
    private PasienPanel pasienPanel;
    private DokterPanel dokterPanel;
    private PemeriksaanPanel pemeriksaanPanel;
    private ObatPanel obatPanel;
    private ResepPanel resepPanel;
    private LaporanPemeriksaanPanel laporanPemeriksaanPanel;

    private JButton btnDashboard;
    private JButton btnPasien;
    private JButton btnDokter;
    private JButton btnPemeriksaan;
    private JButton btnObat;
    private JButton btnResep;
    private JButton btnLaporan;
    private JButton btnLogout;

    public MenuUtama() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Aplikasi Klinik - Menu Utama");
        setSize(1200, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(new Color(33, 47, 61));
        sidebar.setLayout(null);

        JLabel lblApp = new JLabel("KLINIK APP");
        lblApp.setForeground(Color.WHITE);
        lblApp.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblApp.setHorizontalAlignment(SwingConstants.CENTER);
        lblApp.setBounds(0, 25, 230, 35);
        sidebar.add(lblApp);

        JLabel lblSub = new JLabel("Sistem Informasi Klinik");
        lblSub.setForeground(new Color(189, 195, 199));
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setHorizontalAlignment(SwingConstants.CENTER);
        lblSub.setBounds(0, 58, 230, 25);
        sidebar.add(lblSub);

        btnDashboard = new JButton("Dashboard");
        btnDashboard.setBounds(25, 120, 180, 40);
        sidebar.add(btnDashboard);

        btnPasien = new JButton("Data Pasien");
        btnPasien.setBounds(25, 170, 180, 40);
        sidebar.add(btnPasien);

        btnDokter = new JButton("Data Dokter");
        btnDokter.setBounds(25, 220, 180, 40);
        sidebar.add(btnDokter);

        btnPemeriksaan = new JButton("Data Pemeriksaan");
        btnPemeriksaan.setBounds(25, 270, 180, 40);
        sidebar.add(btnPemeriksaan);

        btnObat = new JButton("Data Obat");
        btnObat.setBounds(25, 320, 180, 40);
        sidebar.add(btnObat);

        btnResep = new JButton("Resep Obat");
        btnResep.setBounds(25, 370, 180, 40);
        sidebar.add(btnResep);

        btnLaporan = new JButton("Laporan");
        btnLaporan.setBounds(25, 420, 180, 40);
        sidebar.add(btnLaporan);

        btnLogout = new JButton("Logout");
        btnLogout.setBounds(25, 520, 180, 40);
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(0, 65));
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));
        header.setLayout(null);

        JLabel lblHeader = new JLabel("Aplikasi Klinik Sederhana");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblHeader.setForeground(new Color(44, 62, 80));
        lblHeader.setBounds(25, 15, 350, 35);
        header.add(lblHeader);

        add(header, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(245, 247, 250));

        dashboardPanel = new DashboardPanel(this);
        pasienPanel = new PasienPanel(this);
        dokterPanel = new DokterPanel(this);
        pemeriksaanPanel = new PemeriksaanPanel(this);
        obatPanel = new ObatPanel(this);
        resepPanel = new ResepPanel(this);
        laporanPemeriksaanPanel = new LaporanPemeriksaanPanel(this);

        contentPanel.add(dashboardPanel, "dashboard");
        contentPanel.add(pasienPanel, "pasien");
        contentPanel.add(dokterPanel, "dokter");
        contentPanel.add(pemeriksaanPanel, "pemeriksaan");
        contentPanel.add(obatPanel, "obat");
        contentPanel.add(resepPanel, "resep");
        contentPanel.add(laporanPemeriksaanPanel, "laporan");

        add(contentPanel, BorderLayout.CENTER);

        btnDashboard.addActionListener(e -> showDashboard());
        btnPasien.addActionListener(e -> showPasien());
        btnDokter.addActionListener(e -> showDokter());
        btnPemeriksaan.addActionListener(e -> showPemeriksaan());
        btnObat.addActionListener(e -> showObat());
        btnResep.addActionListener(e -> showResep());
        btnLaporan.addActionListener(e -> showLaporan());

        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        showDashboard();
    }

    public void showDashboard() {
        cardLayout.show(contentPanel, "dashboard");
    }

    public void showPasien() {
        cardLayout.show(contentPanel, "pasien");
    }

    public void showDokter() {
        cardLayout.show(contentPanel, "dokter");
    }

    public void showPemeriksaan() {
        pemeriksaanPanel.refreshData();
        cardLayout.show(contentPanel, "pemeriksaan");
    }

    public void showObat() {
        cardLayout.show(contentPanel, "obat");
    }

    public void showResep() {
        resepPanel.refreshData();
        cardLayout.show(contentPanel, "resep");
    }

    public void showLaporan() {
        laporanPemeriksaanPanel.refreshData();
        cardLayout.show(contentPanel, "laporan");
    }
}