package aplikasiklinik.view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DashboardPanel extends JPanel {

    private MenuUtama menuUtama;

    public DashboardPanel(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
    }

    private void initComponents() {
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("Dashboard");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(30, 25, 300, 40);
        add(lblTitle);

        JLabel lblDesc = new JLabel("Selamat datang di Sistem Informasi Klinik.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblDesc.setForeground(new Color(100, 100, 100));
        lblDesc.setBounds(30, 65, 500, 30);
        add(lblDesc);

        JPanel cardPasien = new JPanel();
        cardPasien.setLayout(null);
        cardPasien.setBackground(Color.WHITE);
        cardPasien.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        cardPasien.setBounds(30, 125, 260, 160);
        add(cardPasien);

        JLabel lblPasienTitle = new JLabel("Data Pasien");
        lblPasienTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPasienTitle.setForeground(new Color(44, 62, 80));
        lblPasienTitle.setBounds(20, 20, 200, 30);
        cardPasien.add(lblPasienTitle);

        JLabel lblPasienDesc = new JLabel("<html>Kelola data pasien klinik seperti tambah, ubah, hapus, dan lihat data.</html>");
        lblPasienDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblPasienDesc.setForeground(new Color(100, 100, 100));
        lblPasienDesc.setBounds(20, 55, 220, 50);
        cardPasien.add(lblPasienDesc);

        JButton btnBukaPasien = new JButton("Buka Data Pasien");
        btnBukaPasien.setBounds(20, 115, 170, 30);
        cardPasien.add(btnBukaPasien);

        btnBukaPasien.addActionListener(e -> {
            menuUtama.showPasien();
        });

        JPanel cardDokter = new JPanel();
        cardDokter.setLayout(null);
        cardDokter.setBackground(Color.WHITE);
        cardDokter.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        cardDokter.setBounds(320, 125, 260, 160);
        add(cardDokter);

        JLabel lblDokterTitle = new JLabel("Data Dokter");
        lblDokterTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblDokterTitle.setForeground(new Color(44, 62, 80));
        lblDokterTitle.setBounds(20, 20, 200, 30);
        cardDokter.add(lblDokterTitle);

        JLabel lblDokterDesc = new JLabel("<html>Kelola data dokter seperti kode dokter, nama dokter, spesialis, dan kontak.</html>");
        lblDokterDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDokterDesc.setForeground(new Color(100, 100, 100));
        lblDokterDesc.setBounds(20, 55, 220, 50);
        cardDokter.add(lblDokterDesc);

        JButton btnBukaDokter = new JButton("Buka Data Dokter");
        btnBukaDokter.setBounds(20, 115, 170, 30);
        cardDokter.add(btnBukaDokter);

        btnBukaDokter.addActionListener(e -> {
            menuUtama.showDokter();
        });
        
        
        JPanel cardPemeriksaan = new JPanel();
        cardPemeriksaan.setLayout(null);
        cardPemeriksaan.setBackground(Color.WHITE);
        cardPemeriksaan.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        cardPemeriksaan.setBounds(610, 125, 260, 160);
        add(cardPemeriksaan);

        JLabel lblPemeriksaanTitle = new JLabel("Data Pemeriksaan");
        lblPemeriksaanTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPemeriksaanTitle.setForeground(new Color(44, 62, 80));
        lblPemeriksaanTitle.setBounds(20, 20, 220, 30);
        cardPemeriksaan.add(lblPemeriksaanTitle);

        JLabel lblPemeriksaanDesc = new JLabel("<html>Kelola pemeriksaan pasien, keluhan, diagnosa, tindakan, biaya, dan status.</html>");
        lblPemeriksaanDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblPemeriksaanDesc.setForeground(new Color(100, 100, 100));
        lblPemeriksaanDesc.setBounds(20, 55, 220, 50);
        cardPemeriksaan.add(lblPemeriksaanDesc);

        JButton btnBukaPemeriksaan = new JButton("Buka Pemeriksaan");
        btnBukaPemeriksaan.setBounds(20, 115, 170, 30);
        cardPemeriksaan.add(btnBukaPemeriksaan);

        btnBukaPemeriksaan.addActionListener(e -> {
            menuUtama.showPemeriksaan();
        });

        JPanel cardObat = new JPanel();
        cardObat.setLayout(null);
        cardObat.setBackground(Color.WHITE);
        cardObat.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        cardObat.setBounds(30, 315, 260, 160);
        add(cardObat);

        JLabel lblObatTitle = new JLabel("Data Obat");
        lblObatTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblObatTitle.setForeground(new Color(44, 62, 80));
        lblObatTitle.setBounds(20, 20, 220, 30);
        cardObat.add(lblObatTitle);

        JLabel lblObatDesc = new JLabel("<html>Kelola data obat seperti kode obat, nama obat, jenis, stok, dan harga.</html>");
        lblObatDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblObatDesc.setForeground(new Color(100, 100, 100));
        lblObatDesc.setBounds(20, 55, 220, 50);
        cardObat.add(lblObatDesc);

        JButton btnBukaObat = new JButton("Buka Data Obat");
        btnBukaObat.setBounds(20, 115, 170, 30);
        cardObat.add(btnBukaObat);

        btnBukaObat.addActionListener(e -> {
            menuUtama.showObat();
        });

       
    }
}