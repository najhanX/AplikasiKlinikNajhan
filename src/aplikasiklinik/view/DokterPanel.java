package aplikasiklinik.view;

import aplikasiklinik.controller.DokterController;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class DokterPanel extends JPanel {

    private MenuUtama menuUtama;

    private JTextField txtId;
    private JTextField txtKodeDokter;
    private JTextField txtNamaDokter;
    private JTextField txtSpesialis;
    private JTextField txtNoHp;
    private JTextField txtAlamat;

    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersih;
    private JButton btnKembali;

    private JTextField txtCari;
    private JTable tableDokter;

    public DokterPanel(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
        new DokterController(this);
    }

    private void initComponents() {
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("Kelola Data Dokter");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(30, 20, 350, 40);
        add(lblTitle);

        JLabel lblDesc = new JLabel("Tambah, ubah, hapus, dan lihat data dokter klinik.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(new Color(100, 100, 100));
        lblDesc.setBounds(30, 58, 500, 25);
        add(lblDesc);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        formPanel.setBounds(30, 100, 900, 170);
        add(formPanel);

        JLabel lblId = new JLabel("ID Dokter");
        lblId.setBounds(20, 20, 100, 25);
        formPanel.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(130, 20, 200, 25);
        txtId.setEditable(false);
        formPanel.add(txtId);

        JLabel lblKode = new JLabel("Kode Dokter");
        lblKode.setBounds(20, 55, 100, 25);
        formPanel.add(lblKode);

        txtKodeDokter = new JTextField();
        txtKodeDokter.setBounds(130, 55, 200, 25);
        formPanel.add(txtKodeDokter);

        JLabel lblNama = new JLabel("Nama Dokter");
        lblNama.setBounds(20, 90, 100, 25);
        formPanel.add(lblNama);

        txtNamaDokter = new JTextField();
        txtNamaDokter.setBounds(130, 90, 200, 25);
        formPanel.add(txtNamaDokter);

        JLabel lblSpesialis = new JLabel("Spesialis");
        lblSpesialis.setBounds(370, 20, 100, 25);
        formPanel.add(lblSpesialis);

        txtSpesialis = new JTextField();
        txtSpesialis.setBounds(480, 20, 200, 25);
        formPanel.add(txtSpesialis);

        JLabel lblNoHp = new JLabel("No HP");
        lblNoHp.setBounds(370, 55, 100, 25);
        formPanel.add(lblNoHp);

        txtNoHp = new JTextField();
        txtNoHp.setBounds(480, 55, 200, 25);
        formPanel.add(txtNoHp);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(370, 90, 100, 25);
        formPanel.add(lblAlamat);

        txtAlamat = new JTextField();
        txtAlamat.setBounds(480, 90, 200, 25);
        formPanel.add(txtAlamat);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(710, 20, 130, 30);
        formPanel.add(btnSimpan);

        btnUbah = new JButton("Ubah");
        btnUbah.setBounds(710, 55, 130, 30);
        formPanel.add(btnUbah);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(710, 90, 130, 30);
        formPanel.add(btnHapus);

        btnBersih = new JButton("Bersihkan");
        btnBersih.setBounds(560, 125, 130, 30);
        formPanel.add(btnBersih);

        btnKembali = new JButton("Kembali");
        btnKembali.setBounds(710, 125, 130, 30);
        formPanel.add(btnKembali);

        JLabel lblCari = new JLabel("Cari");
        lblCari.setBounds(30, 282, 50, 25);
        add(lblCari);

        txtCari = new JTextField();
        txtCari.setBounds(80, 282, 350, 25);
        add(txtCari);

        tableDokter = new JTable();
        tableDokter.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(tableDokter);
        scrollPane.setBounds(30, 320, 900, 230);
        add(scrollPane);
    }

    public void kembaliKeDashboard() {
        menuUtama.showDashboard();
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtKodeDokter() {
        return txtKodeDokter;
    }

    public JTextField getTxtNamaDokter() {
        return txtNamaDokter;
    }

    public JTextField getTxtSpesialis() {
        return txtSpesialis;
    }

    public JTextField getTxtNoHp() {
        return txtNoHp;
    }

    public JTextField getTxtAlamat() {
        return txtAlamat;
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

    public JButton getBtnKembali() {
        return btnKembali;
    }

    public JTable getTableDokter() {
        return tableDokter;
    }
    
    public JTextField getTxtCari() {
        return txtCari;
    }
}