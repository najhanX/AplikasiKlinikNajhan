package aplikasiklinik.view;

import aplikasiklinik.controller.PasienController;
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

public class PasienPanel extends JPanel {

    private MenuUtama menuUtama;

    private JTextField txtId;
    private JTextField txtNik;
    private JTextField txtNama;
    private JComboBox<String> cmbJenisKelamin;
    private JTextField txtAlamat;
    private JTextField txtHp;
    
    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersih;
    private JButton btnKembali;

    private JTextField txtCari;
    private JTable tablePasien;

    public PasienPanel(MenuUtama menuUtama) {
        this.menuUtama = menuUtama;
        initComponents();
        new PasienController(this);
    }

    private void initComponents() {
        setLayout(null);
        setBackground(new Color(245, 247, 250));

        JLabel lblTitle = new JLabel("Kelola Data Pasien");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBounds(30, 20, 350, 40);
        add(lblTitle);

        JLabel lblDesc = new JLabel("Tambah, ubah, hapus, dan lihat data pasien klinik.");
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

        JLabel lblId = new JLabel("ID Pasien");
        lblId.setBounds(20, 20, 100, 25);
        formPanel.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(130, 20, 200, 25);
        txtId.setEditable(false);
        formPanel.add(txtId);

        JLabel lblNik = new JLabel("NIK");
        lblNik.setBounds(20, 55, 100, 25);
        formPanel.add(lblNik);

        txtNik = new JTextField();
        txtNik.setBounds(130, 55, 200, 25);
        formPanel.add(txtNik);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(20, 90, 100, 25);
        formPanel.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(130, 90, 200, 25);
        formPanel.add(txtNama);

        JLabel lblJk = new JLabel("Jenis Kelamin");
        lblJk.setBounds(370, 20, 100, 25);
        formPanel.add(lblJk);

        cmbJenisKelamin = new JComboBox<>();
        cmbJenisKelamin.addItem("Laki-laki");
        cmbJenisKelamin.addItem("Perempuan");
        cmbJenisKelamin.setBounds(480, 20, 200, 25);
        formPanel.add(cmbJenisKelamin);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(370, 55, 100, 25);
        formPanel.add(lblAlamat);

        txtAlamat = new JTextField();
        txtAlamat.setBounds(480, 55, 200, 25);
        formPanel.add(txtAlamat);

        JLabel lblHp = new JLabel("No HP");
        lblHp.setBounds(370, 90, 100, 25);
        formPanel.add(lblHp);

        txtHp = new JTextField();
        txtHp.setBounds(480, 90, 200, 25);
        formPanel.add(txtHp);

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

        tablePasien = new JTable();
        tablePasien.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(tablePasien);
        scrollPane.setBounds(30, 320, 900, 230);
        add(scrollPane);
    }

    public void kembaliKeDashboard() {
        menuUtama.showDashboard();
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtNik() {
        return txtNik;
    }

    public JTextField getTxtNama() {
        return txtNama;
    }

    public JComboBox<String> getCmbJenisKelamin() {
        return cmbJenisKelamin;
    }

    public JTextField getTxtAlamat() {
        return txtAlamat;
    }

    public JTextField getTxtHp() {
        return txtHp;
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

    public JTable getTablePasien() {
        return tablePasien;
    }
    
    public JTextField getTxtCari() {
        return txtCari;
    }
}