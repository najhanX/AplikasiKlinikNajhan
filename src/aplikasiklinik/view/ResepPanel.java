package aplikasiklinik.view;

import aplikasiklinik.controller.ResepController;
import aplikasiklinik.model.Obat;
import aplikasiklinik.model.Pemeriksaan;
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

public class ResepPanel extends JPanel {

    private MenuUtama menuUtama;
    private ResepController controller;

    private JTextField txtId;
    private JComboBox<Pemeriksaan> cmbPemeriksaan;
    private JComboBox<Obat> cmbObat;
    private JTextField txtJumlah;
    private JTextField txtAturanPakai;
    private JTextField txtHarga;
    private JTextField txtSubtotal;

    private JButton btnSimpan;
    private JButton btnHitung;
    private JButton btnRefresh;
    private JButton btnHapus;
    private JButton btnBersih;
    private JButton btnKembali;

    private JTextField txtCari;
    private JTable tableResep;

    public ResepPanel(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
        controller = new ResepController(this);
    }

    private void initComponents() {
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("Kelola Resep Obat");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(30, 20, 350, 40);
        add(lblTitle);

        JLabel lblDesc = new JLabel("Kelola resep obat, kurangi stok otomatis, dan selesaikan pemeriksaan.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(new Color(100, 100, 100));
        lblDesc.setBounds(30, 58, 700, 25);
        add(lblDesc);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        formPanel.setBounds(30, 100, 900, 205);
        add(formPanel);

        JLabel lblId = new JLabel("ID Resep");
        lblId.setBounds(20, 20, 110, 25);
        formPanel.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(140, 20, 200, 25);
        txtId.setEditable(false);
        formPanel.add(txtId);

        JLabel lblPemeriksaan = new JLabel("Pemeriksaan");
        lblPemeriksaan.setBounds(20, 55, 110, 25);
        formPanel.add(lblPemeriksaan);

        cmbPemeriksaan = new JComboBox<>();
        cmbPemeriksaan.setBounds(140, 55, 200, 25);
        formPanel.add(cmbPemeriksaan);

        JLabel lblObat = new JLabel("Obat");
        lblObat.setBounds(20, 90, 110, 25);
        formPanel.add(lblObat);

        cmbObat = new JComboBox<>();
        cmbObat.setBounds(140, 90, 200, 25);
        formPanel.add(cmbObat);

        JLabel lblJumlah = new JLabel("Jumlah");
        lblJumlah.setBounds(20, 125, 110, 25);
        formPanel.add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(140, 125, 200, 25);
        formPanel.add(txtJumlah);

        JLabel lblAturan = new JLabel("Aturan Pakai");
        lblAturan.setBounds(380, 20, 110, 25);
        formPanel.add(lblAturan);

        txtAturanPakai = new JTextField();
        txtAturanPakai.setBounds(500, 20, 200, 25);
        formPanel.add(txtAturanPakai);

        JLabel lblHarga = new JLabel("Harga Obat");
        lblHarga.setBounds(380, 55, 110, 25);
        formPanel.add(lblHarga);

        txtHarga = new JTextField();
        txtHarga.setBounds(500, 55, 200, 25);
        txtHarga.setEditable(false);
        formPanel.add(txtHarga);

        JLabel lblSubtotal = new JLabel("Subtotal");
        lblSubtotal.setBounds(380, 90, 110, 25);
        formPanel.add(lblSubtotal);

        txtSubtotal = new JTextField();
        txtSubtotal.setBounds(500, 90, 200, 25);
        txtSubtotal.setEditable(false);
        formPanel.add(txtSubtotal);

        btnHitung = new JButton("Hitung");
        btnHitung.setBounds(380, 125, 100, 30);
        formPanel.add(btnHitung);

        btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(500, 125, 100, 30);
        formPanel.add(btnRefresh);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(740, 20, 120, 30);
        formPanel.add(btnSimpan);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(740, 55, 120, 30);
        formPanel.add(btnHapus);

        btnBersih = new JButton("Bersihkan");
        btnBersih.setBounds(740, 90, 120, 30);
        formPanel.add(btnBersih);

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(740, 125, 120, 30);
        formPanel.add(btnKembali);

        JLabel lblInfo = new JLabel("Catatan: pemeriksaan yang tampil hanya yang statusnya Menunggu Obat.");
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setBounds(20, 170, 650, 25);
        formPanel.add(lblInfo);

        JLabel lblCari = new JLabel("Cari");
        lblCari.setBounds(30, 315, 50, 25);
        add(lblCari);

        txtCari = new JTextField();
        txtCari.setBounds(80, 315, 350, 25);
        add(txtCari);

        tableResep = new JTable();
        tableResep.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(tableResep);
        scrollPane.setBounds(30, 350, 900, 200);
        add(scrollPane);
    }

    public void refreshData() {
        if (controller != null) {
            controller.refreshData();
        }
    }

    public void kembaliKeDashboard() {
        menuUtama.showDashboard();
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JComboBox<Pemeriksaan> getCmbPemeriksaan() {
        return cmbPemeriksaan;
    }

    public JComboBox<Obat> getCmbObat() {
        return cmbObat;
    }

    public JTextField getTxtJumlah() {
        return txtJumlah;
    }

    public JTextField getTxtAturanPakai() {
        return txtAturanPakai;
    }

    public JTextField getTxtHarga() {
        return txtHarga;
    }

    public JTextField getTxtSubtotal() {
        return txtSubtotal;
    }

    public JButton getBtnSimpan() {
        return btnSimpan;
    }

    public JButton getBtnHitung() {
        return btnHitung;
    }

    public JButton getBtnRefresh() {
        return btnRefresh;
    }

    public JButton getBtnHapus() {
        return btnHapus;
    }

    public JButton getBtnBersih() {
        return btnBersih;
    }

    public JButton getBtnKembali() {
        return btnKembali;
    }

    public JTextField getTxtCari() {
        return txtCari;
    }

    public JTable getTableResep() {
        return tableResep;
    }
}