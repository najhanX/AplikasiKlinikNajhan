package aplikasiklinik.controller;

import aplikasiklinik.dao.DokterDAO;
import aplikasiklinik.model.Dokter;
import aplikasiklinik.view.DokterPanel;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class DokterController {

    private DokterPanel view;
    private DokterDAO dokterDAO;

    public DokterController(DokterPanel view) {
        this.view = view;
        this.dokterDAO = new DokterDAO();

        tampilData();

        this.view.getBtnSimpan().addActionListener(e -> simpanData());
        this.view.getBtnUbah().addActionListener(e -> ubahData());
        this.view.getBtnHapus().addActionListener(e -> hapusData());
        this.view.getBtnBersih().addActionListener(e -> bersihkanForm());
        this.view.getBtnKembali().addActionListener(e -> view.kembaliKeDashboard());

        this.view.getTableDokter().addMouseListener(new java.awt.event.MouseAdapter() {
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
        model.addColumn("Kode");
        model.addColumn("Nama Dokter");
        model.addColumn("Spesialis");
        model.addColumn("No HP");
        model.addColumn("Alamat");

        String keyword = "";

        if (view.getTxtCari() != null) {
            keyword = view.getTxtCari().getText().toLowerCase();
        }

        List<Dokter> listDokter = dokterDAO.getAllDokter();

        for (Dokter dokter : listDokter) {
            if (
                String.valueOf(dokter.getIdDokter()).toLowerCase().contains(keyword)
                || aman(dokter.getKodeDokter().toLowerCase()).contains(keyword)
                || aman(dokter.getNamaDokter().toLowerCase()).contains(keyword)
                || aman(dokter.getSpesialis().toLowerCase()).contains(keyword)
                || aman(dokter.getNoHp().toLowerCase()).contains(keyword)
                || aman(dokter.getAlamat().toLowerCase()).contains(keyword)
            ) {
                model.addRow(new Object[]{
                    dokter.getIdDokter(),
                    dokter.getKodeDokter(),
                    dokter.getNamaDokter(),
                    dokter.getSpesialis(),
                    dokter.getNoHp(),
                    dokter.getAlamat()
                });
            }
        }

        view.getTableDokter().setModel(model);
    }

    private void simpanData() {
        String kodeDokter = view.getTxtKodeDokter().getText();
        String namaDokter = view.getTxtNamaDokter().getText();
        String spesialis = view.getTxtSpesialis().getText();
        String noHp = view.getTxtNoHp().getText();
        String alamat = view.getTxtAlamat().getText();

        if (kodeDokter.isEmpty() || namaDokter.isEmpty() || spesialis.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Kode dokter, nama dokter, dan spesialis wajib diisi!");
            return;
        }

        Dokter dokter = new Dokter();
        dokter.setKodeDokter(kodeDokter);
        dokter.setNamaDokter(namaDokter);
        dokter.setSpesialis(spesialis);
        dokter.setNoHp(noHp);
        dokter.setAlamat(alamat);

        boolean berhasil = dokterDAO.insertDokter(dokter);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data dokter berhasil disimpan.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data dokter gagal disimpan.");
        }
    }

    private void ubahData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data dokter yang ingin diubah!");
            return;
        }

        Dokter dokter = new Dokter();
        dokter.setIdDokter(Integer.parseInt(id));
        dokter.setKodeDokter(view.getTxtKodeDokter().getText());
        dokter.setNamaDokter(view.getTxtNamaDokter().getText());
        dokter.setSpesialis(view.getTxtSpesialis().getText());
        dokter.setNoHp(view.getTxtNoHp().getText());
        dokter.setAlamat(view.getTxtAlamat().getText());

        boolean berhasil = dokterDAO.updateDokter(dokter);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data dokter berhasil diubah.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data dokter gagal diubah.");
        }
    }

    private void hapusData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data dokter yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus data dokter ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = dokterDAO.deleteDokter(Integer.parseInt(id));

            if (berhasil) {
                JOptionPane.showMessageDialog(view, "Data dokter berhasil dihapus.");
                tampilData();
                bersihkanForm();
            } else {
                JOptionPane.showMessageDialog(view, "Data dokter gagal dihapus.");
            }
        }
    }

    private void pilihDataTabel() {
        int baris = view.getTableDokter().getSelectedRow();

        if (baris != -1) {
            view.getTxtId().setText(view.getTableDokter().getValueAt(baris, 0).toString());
            view.getTxtKodeDokter().setText(view.getTableDokter().getValueAt(baris, 1).toString());
            view.getTxtNamaDokter().setText(view.getTableDokter().getValueAt(baris, 2).toString());
            view.getTxtSpesialis().setText(view.getTableDokter().getValueAt(baris, 3).toString());
            view.getTxtNoHp().setText(view.getTableDokter().getValueAt(baris, 4).toString());
            view.getTxtAlamat().setText(view.getTableDokter().getValueAt(baris, 5).toString());
        }
    }

    private void bersihkanForm() {
        view.getTxtId().setText("");
        view.getTxtKodeDokter().setText("");
        view.getTxtNamaDokter().setText("");
        view.getTxtSpesialis().setText("");
        view.getTxtNoHp().setText("");
        view.getTxtAlamat().setText("");
        view.getTableDokter().clearSelection();
    }
    
    private String aman(String teks) {
        return teks == null ? "" : teks.toLowerCase();
    }
}