package aplikasiklinik.controller;

import aplikasiklinik.dao.PasienDAO;
import aplikasiklinik.model.Pasien;
import aplikasiklinik.view.PasienPanel;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class PasienController {

    private PasienPanel view;
    private PasienDAO pasienDAO;

    public PasienController(PasienPanel view) {
        this.view = view;
        this.pasienDAO = new PasienDAO();

        tampilData();

        this.view.getBtnSimpan().addActionListener(e -> simpanData());
        this.view.getBtnUbah().addActionListener(e -> ubahData());
        this.view.getBtnHapus().addActionListener(e -> hapusData());
        this.view.getBtnBersih().addActionListener(e -> bersihkanForm());
        this.view.getBtnKembali().addActionListener(e -> view.kembaliKeDashboard());

        this.view.getTablePasien().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pilihDataTabel();
            }
        });
        
        this.view.getTxtCari().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                tampilData();
            }

            public void removeUpdate(DocumentEvent e) {
                tampilData();
            }

            public void changedUpdate(DocumentEvent e) {
                tampilData();
            }
        });
    }

    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("NIK");
        model.addColumn("Nama");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Alamat");
        model.addColumn("No HP");

        String keyword = "";

        if (view.getTxtCari() != null) {
            keyword = view.getTxtCari().getText().toLowerCase();
        }

        List<Pasien> listPasien = pasienDAO.getAllPasien();

        for (Pasien pasien : listPasien) {
            if (
                String.valueOf(pasien.getIdPasien()).toLowerCase().contains(keyword)
                || aman(pasien.getNik().toLowerCase()).contains(keyword)
                || aman(pasien.getNama().toLowerCase()).contains(keyword)
                || aman(pasien.getJenisKelamin().toLowerCase()).contains(keyword)
                || aman(pasien.getAlamat().toLowerCase()).contains(keyword)
                || aman(pasien.getNoHp().toLowerCase()).contains(keyword)
            ) {
                model.addRow(new Object[]{
                    pasien.getIdPasien(),
                    pasien.getNik(),
                    pasien.getNama(),
                    pasien.getJenisKelamin(),
                    pasien.getAlamat(),
                    pasien.getNoHp()
                });
            }
        }

        view.getTablePasien().setModel(model);
    }

    private void simpanData() {
        String nik = view.getTxtNik().getText();
        String nama = view.getTxtNama().getText();
        String jenisKelamin = view.getCmbJenisKelamin().getSelectedItem().toString();
        String alamat = view.getTxtAlamat().getText();
        String noHp = view.getTxtHp().getText();

        if (nik.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(view, "NIK dan nama pasien wajib diisi!");
            return;
        }

        Pasien pasien = new Pasien();
        pasien.setNik(nik);
        pasien.setNama(nama);
        pasien.setJenisKelamin(jenisKelamin);
        pasien.setAlamat(alamat);
        pasien.setNoHp(noHp);

        boolean berhasil = pasienDAO.insertPasien(pasien);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data pasien berhasil disimpan.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data pasien gagal disimpan.");
        }
    }

    private void ubahData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data pasien yang ingin diubah!");
            return;
        }

        Pasien pasien = new Pasien();
        pasien.setIdPasien(Integer.parseInt(id));
        pasien.setNik(view.getTxtNik().getText());
        pasien.setNama(view.getTxtNama().getText());
        pasien.setJenisKelamin(view.getCmbJenisKelamin().getSelectedItem().toString());
        pasien.setAlamat(view.getTxtAlamat().getText());
        pasien.setNoHp(view.getTxtHp().getText());

        boolean berhasil = pasienDAO.updatePasien(pasien);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data pasien berhasil diubah.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data pasien gagal diubah.");
        }
    }

    private void hapusData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data pasien yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = pasienDAO.deletePasien(Integer.parseInt(id));

            if (berhasil) {
                JOptionPane.showMessageDialog(view, "Data pasien berhasil dihapus.");
                tampilData();
                bersihkanForm();
            } else {
                JOptionPane.showMessageDialog(view, "Data pasien gagal dihapus.");
            }
        }
    }

    private void pilihDataTabel() {
        int baris = view.getTablePasien().getSelectedRow();

        if (baris != -1) {
            view.getTxtId().setText(view.getTablePasien().getValueAt(baris, 0).toString());
            view.getTxtNik().setText(view.getTablePasien().getValueAt(baris, 1).toString());
            view.getTxtNama().setText(view.getTablePasien().getValueAt(baris, 2).toString());
            view.getCmbJenisKelamin().setSelectedItem(view.getTablePasien().getValueAt(baris, 3).toString());
            view.getTxtAlamat().setText(view.getTablePasien().getValueAt(baris, 4).toString());
            view.getTxtHp().setText(view.getTablePasien().getValueAt(baris, 5).toString());
        }
    }

    private void bersihkanForm() {
        view.getTxtId().setText("");
        view.getTxtNik().setText("");
        view.getTxtNama().setText("");
        view.getCmbJenisKelamin().setSelectedIndex(0);
        view.getTxtAlamat().setText("");
        view.getTxtHp().setText("");
        view.getTablePasien().clearSelection();
    }
    
    private String aman(String teks) {

        return teks == null ? "" : teks.toLowerCase();

    }
}