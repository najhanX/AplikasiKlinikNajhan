package aplikasiklinik.view;

import aplikasiklinik.controller.LaporanPemeriksaanController;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class LaporanPemeriksaanPanel extends JPanel {

    private MenuUtama menuUtama;
    private LaporanPemeriksaanController controller;

    private JTextField txtTanggalDari;
    private JTextField txtTanggalSampai;
    private JComboBox<String> cmbStatus;
    private JTextField txtCari;

    private JButton btnFilter;
    private JButton btnReset;
    private JButton btnCetak;
    private JButton btnKembali;

    private JTable tableLaporan;

    public LaporanPemeriksaanPanel(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
        controller = new LaporanPemeriksaanController(this);
    }

    private void initComponents() {
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("Laporan Pemeriksaan Pasien");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(30, 20, 450, 40);
        add(lblTitle);

        JLabel lblDesc = new JLabel("Laporan data pemeriksaan pasien berdasarkan tanggal dan status.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(new Color(100, 100, 100));
        lblDesc.setBounds(30, 58, 650, 25);
        add(lblDesc);

        JPanel filterPanel = new JPanel();
        filterPanel.setLayout(null);
        filterPanel.setBackground(Color.WHITE);
        filterPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        filterPanel.setBounds(30, 100, 900, 130);
        add(filterPanel);

        JLabel lblDari = new JLabel("Dari Tanggal");
        lblDari.setBounds(20, 20, 100, 25);
        filterPanel.add(lblDari);

        txtTanggalDari = new JTextField();
        txtTanggalDari.setBounds(130, 20, 150, 25);
        filterPanel.add(txtTanggalDari);

        JLabel lblFormat1 = new JLabel("format: yyyy-mm-dd");
        lblFormat1.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFormat1.setForeground(Color.GRAY);
        lblFormat1.setBounds(130, 43, 150, 20);
        filterPanel.add(lblFormat1);

        JLabel lblSampai = new JLabel("Sampai Tanggal");
        lblSampai.setBounds(310, 20, 110, 25);
        filterPanel.add(lblSampai);

        txtTanggalSampai = new JTextField();
        txtTanggalSampai.setBounds(430, 20, 150, 25);
        filterPanel.add(txtTanggalSampai);

        JLabel lblFormat2 = new JLabel("format: yyyy-mm-dd");
        lblFormat2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFormat2.setForeground(Color.GRAY);
        lblFormat2.setBounds(430, 43, 150, 20);
        filterPanel.add(lblFormat2);

        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(610, 20, 80, 25);
        filterPanel.add(lblStatus);

        cmbStatus = new JComboBox<>();
        cmbStatus.addItem("Semua Status");
        cmbStatus.addItem("Sedang Menunggu");
        cmbStatus.addItem("Sedang Diperiksa");
        cmbStatus.addItem("Menunggu Obat");
        cmbStatus.addItem("Selesai");
        cmbStatus.setBounds(680, 20, 170, 25);
        filterPanel.add(cmbStatus);

        JLabel lblCari = new JLabel("Cari");
        lblCari.setBounds(20, 75, 100, 25);
        filterPanel.add(lblCari);

        txtCari = new JTextField();
        txtCari.setBounds(130, 75, 300, 25);
        filterPanel.add(txtCari);

        btnFilter = new JButton("Filter");
        btnFilter.setBounds(460, 75, 90, 30);
        filterPanel.add(btnFilter);

        btnReset = new JButton("Reset");
        btnReset.setBounds(560, 75, 90, 30);
        filterPanel.add(btnReset);

        btnCetak = new JButton("Cetak");
        btnCetak.setBounds(660, 75, 90, 30);
        filterPanel.add(btnCetak);

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(760, 75, 90, 30);
        filterPanel.add(btnKembali);

        tableLaporan = new JTable();
        tableLaporan.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(tableLaporan);
        scrollPane.setBounds(30, 250, 900, 300);
        add(scrollPane);
    }

    public void kembaliKeDashboard() {
        menuUtama.showDashboard();
    }

    public void refreshData() {
        if (controller != null) {
            controller.refreshData();
        }
    }

    public JTextField getTxtTanggalDari() {
        return txtTanggalDari;
    }

    public JTextField getTxtTanggalSampai() {
        return txtTanggalSampai;
    }

    public JComboBox<String> getCmbStatus() {
        return cmbStatus;
    }

    public JTextField getTxtCari() {
        return txtCari;
    }

    public JButton getBtnFilter() {
        return btnFilter;
    }

    public JButton getBtnReset() {
        return btnReset;
    }

    public JButton getBtnCetak() {
        return btnCetak;
    }

    public JButton getBtnKembali() {
        return btnKembali;
    }

    public JTable getTableLaporan() {
        return tableLaporan;
    }
}