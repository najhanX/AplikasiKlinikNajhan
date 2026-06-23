package aplikasiklinik.view;

import aplikasiklinik.controller.PemeriksaanController;
import aplikasiklinik.model.Dokter;
import aplikasiklinik.model.Pasien;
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

public class PemeriksaanPanel extends JPanel {
    private PemeriksaanController controller;

    private MenuUtama menuUtama;

    private JTextField txtId;
    private JTextField txtTanggal;
    private JComboBox<Pasien> cmbPasien;
    private JComboBox<Dokter> cmbDokter;
    private JTextField txtKeluhan;
    private JTextField txtDiagnosa;
    private JTextField txtTindakan;
    private JTextField txtBiaya;
    private JComboBox<String> cmbStatus;
    

    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersih;
    private JButton btnUbahStatus;
    private JButton btnKembali;

    private JTextField txtCari;
    private JTable tablePemeriksaan;

    public PemeriksaanPanel(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
        controller = new PemeriksaanController(this);
    }

    private void initComponents() {
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("Kelola Data Pemeriksaan");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(30, 20, 400, 40);
        add(lblTitle);

        JLabel lblDesc = new JLabel("Kelola pemeriksaan pasien dan ubah status antrean.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(new Color(100, 100, 100));
        lblDesc.setBounds(30, 58, 600, 25);
        add(lblDesc);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        formPanel.setBounds(30, 100, 900, 205);
        add(formPanel);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 20, 100, 25);
        formPanel.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(130, 20, 180, 25);
        txtId.setEditable(false);
        formPanel.add(txtId);

        JLabel lblTanggal = new JLabel("Tanggal");
        lblTanggal.setBounds(20, 55, 100, 25);
        formPanel.add(lblTanggal);

        txtTanggal = new JTextField();
        txtTanggal.setBounds(130, 55, 180, 25);
        formPanel.add(txtTanggal);

        JLabel lblFormat = new JLabel("format: yyyy-mm-dd");
        lblFormat.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFormat.setForeground(Color.GRAY);
        lblFormat.setBounds(130, 78, 180, 20);
        formPanel.add(lblFormat);

        JLabel lblPasien = new JLabel("Pasien");
        lblPasien.setBounds(20, 105, 100, 25);
        formPanel.add(lblPasien);

        cmbPasien = new JComboBox<>();
        cmbPasien.setBounds(130, 105, 180, 25);
        formPanel.add(cmbPasien);

        JLabel lblDokter = new JLabel("Dokter");
        lblDokter.setBounds(20, 140, 100, 25);
        formPanel.add(lblDokter);

        cmbDokter = new JComboBox<>();
        cmbDokter.setBounds(130, 140, 180, 25);
        formPanel.add(cmbDokter);

        JLabel lblKeluhan = new JLabel("Keluhan");
        lblKeluhan.setBounds(340, 20, 100, 25);
        formPanel.add(lblKeluhan);

        txtKeluhan = new JTextField();
        txtKeluhan.setBounds(450, 20, 180, 25);
        formPanel.add(txtKeluhan);

        JLabel lblDiagnosa = new JLabel("Diagnosa");
        lblDiagnosa.setBounds(340, 55, 100, 25);
        formPanel.add(lblDiagnosa);

        txtDiagnosa = new JTextField();
        txtDiagnosa.setBounds(450, 55, 180, 25);
        formPanel.add(txtDiagnosa);

        JLabel lblTindakan = new JLabel("Tindakan");
        lblTindakan.setBounds(340, 90, 100, 25);
        formPanel.add(lblTindakan);

        txtTindakan = new JTextField();
        txtTindakan.setBounds(450, 90, 180, 25);
        formPanel.add(txtTindakan);

        JLabel lblBiaya = new JLabel("Biaya");
        lblBiaya.setBounds(340, 125, 100, 25);
        formPanel.add(lblBiaya);

        txtBiaya = new JTextField();
        txtBiaya.setBounds(450, 125, 180, 25);
        formPanel.add(txtBiaya);

        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(660, 20, 100, 25);
        formPanel.add(lblStatus);

        cmbStatus = new JComboBox<>();
        cmbStatus.addItem("Sedang Menunggu");
        cmbStatus.addItem("Sedang Diperiksa");
        cmbStatus.addItem("Menunggu Obat");
        cmbStatus.addItem("Selesai");
        cmbStatus.setBounds(730, 20, 140, 25);
        cmbStatus.setEnabled(false);
        formPanel.add(cmbStatus);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(660, 60, 100, 30);
        formPanel.add(btnSimpan);

        btnUbah = new JButton("Ubah");
        btnUbah.setBounds(770, 60, 100, 30);
        formPanel.add(btnUbah);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(660, 95, 100, 30);
        formPanel.add(btnHapus);

        btnBersih = new JButton("Bersihkan");
        btnBersih.setBounds(770, 95, 100, 30);
        formPanel.add(btnBersih);

        btnUbahStatus = new JButton("Ubah Status");
        btnUbahStatus.setBounds(660, 130, 210, 30);
        formPanel.add(btnUbahStatus);

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(660, 165, 210, 30);
        formPanel.add(btnKembali);

        JLabel lblCari = new JLabel("Cari");
        lblCari.setBounds(30, 312, 50, 25);
        add(lblCari);

        txtCari = new JTextField();
        txtCari.setBounds(80, 312, 350, 25);
        add(txtCari);

        tablePemeriksaan = new JTable();
        tablePemeriksaan.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(tablePemeriksaan);
        scrollPane.setBounds(30, 345, 900, 205);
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

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtTanggal() {
        return txtTanggal;
    }

    public JComboBox<Pasien> getCmbPasien() {
        return cmbPasien;
    }

    public JComboBox<Dokter> getCmbDokter() {
        return cmbDokter;
    }

    public JTextField getTxtKeluhan() {
        return txtKeluhan;
    }

    public JTextField getTxtDiagnosa() {
        return txtDiagnosa;
    }

    public JTextField getTxtTindakan() {
        return txtTindakan;
    }

    public JTextField getTxtBiaya() {
        return txtBiaya;
    }

    public JComboBox<String> getCmbStatus() {
        return cmbStatus;
    }

    public JButton getBtnSimpan() {
        return btnSimpan;
    }

    public JButton getBtnUbah() {
        return btnUbah;
    }

    public JButton getBtnHapus() {
        return btnHapus;
    }

    public JButton getBtnBersih() {
        return btnBersih;
    }

    public JButton getBtnUbahStatus() {
        return btnUbahStatus;
    }

    public JButton getBtnKembali() {
        return btnKembali;
    }

    public JTable getTablePemeriksaan() {
        return tablePemeriksaan;
    }
    
    public JTextField getTxtCari() {
        return txtCari;
    }
    
}