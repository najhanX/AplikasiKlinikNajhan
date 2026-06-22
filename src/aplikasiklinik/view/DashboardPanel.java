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

        JPanel cardPasien = buatCard(
                "Data Pasien",
                "Kelola data pasien klinik seperti tambah, ubah, hapus, dan lihat data.",
                "Buka Data Pasien",
                30,
                125
        );
        add(cardPasien);
        JButton btnPasien = (JButton) cardPasien.getComponent(2);
        btnPasien.addActionListener(e -> menuUtama.showPasien());

        JPanel cardDokter = buatCard(
                "Data Dokter",
                "Kelola data dokter seperti kode dokter, nama dokter, spesialis, dan kontak.",
                "Buka Data Dokter",
                320,
                125
        );
        add(cardDokter);
        JButton btnDokter = (JButton) cardDokter.getComponent(2);
        btnDokter.addActionListener(e -> menuUtama.showDokter());

        JPanel cardPemeriksaan = buatCard(
                "Data Pemeriksaan",
                "Kelola pemeriksaan pasien, keluhan, diagnosa, tindakan, biaya, dan status.",
                "Buka Pemeriksaan",
                610,
                125
        );
        add(cardPemeriksaan);
        JButton btnPemeriksaan = (JButton) cardPemeriksaan.getComponent(2);
        btnPemeriksaan.addActionListener(e -> menuUtama.showPemeriksaan());

        JPanel cardObat = buatCard(
                "Data Obat",
                "Kelola data obat seperti kode obat, nama obat, jenis, stok, dan harga.",
                "Buka Data Obat",
                30,
                315
        );
        add(cardObat);
        JButton btnObat = (JButton) cardObat.getComponent(2);
        btnObat.addActionListener(e -> menuUtama.showObat());

        JPanel cardResep = buatCard(
                "Resep Obat",
                "Kelola resep obat berdasarkan pemeriksaan dan stok obat yang tersedia.",
                "Buka Resep Obat",
                320,
                315
        );
        add(cardResep);
        JButton btnResep = (JButton) cardResep.getComponent(2);
        btnResep.addActionListener(e -> menuUtama.showResep());

        JPanel cardLaporan = buatCard(
                "Laporan",
                "Lihat dan cetak laporan pemeriksaan pasien berdasarkan tanggal dan status.",
                "Buka Laporan",
                610,
                315
        );
        add(cardLaporan);
        JButton btnLaporan = (JButton) cardLaporan.getComponent(2);
        btnLaporan.addActionListener(e -> menuUtama.showLaporan());
    }

    private JPanel buatCard(String judul, String deskripsi, String tombol, int x, int y) {
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        card.setBounds(x, y, 260, 160);

        JLabel lblTitle = new JLabel(judul);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(20, 20, 220, 30);
        card.add(lblTitle);

        JLabel lblDesc = new JLabel("<html>" + deskripsi + "</html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDesc.setForeground(new Color(100, 100, 100));
        lblDesc.setBounds(20, 55, 220, 50);
        card.add(lblDesc);

        JButton btn = new JButton(tombol);
        btn.setBounds(20, 115, 170, 30);
        card.add(btn);

        return card;
    }
}