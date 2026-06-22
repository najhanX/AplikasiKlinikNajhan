package aplikasiklinik.controller;

import aplikasiklinik.dao.ObatDAO;
import aplikasiklinik.model.Obat;
import aplikasiklinik.view.ObatPanel;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ObatController {

    private ObatPanel view;
    private ObatDAO obatDAO;

    public ObatController(ObatPanel view) {
        this.view = view;
        this.obatDAO = new ObatDAO();

        tampilData();

        this.view.getBtnSimpan().addActionListener(e -> simpanData());
        this.view.getBtnUbah().addActionListener(e -> ubahData());
        this.view.getBtnHapus().addActionListener(e -> hapusData());
        this.view.getBtnBersih().addActionListener(e -> bersihkanForm());
        this.view.getBtnKembali().addActionListener(e -> view.kembaliKeDashboard());

        this.view.getTableObat().addMouseListener(new java.awt.event.MouseAdapter() {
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
        model.addColumn("Kode Obat");
        model.addColumn("Nama Obat");
        model.addColumn("Jenis Obat");
        model.addColumn("Stok");
        model.addColumn("Harga");

        String keyword = "";

        if (view.getTxtCari() != null) {
            keyword = view.getTxtCari().getText().toLowerCase();
        }

        List<Obat> listObat = obatDAO.getAllObat();

        for (Obat obat : listObat) {
            if (
                String.valueOf(obat.getIdObat()).toLowerCase().contains(keyword)
                || aman(obat.getKodeObat().toLowerCase()).contains(keyword)
                || aman(obat.getNamaObat().toLowerCase()).contains(keyword)
                || aman(obat.getJenisObat().toLowerCase()).contains(keyword)
                || aman(String.valueOf(obat.getStok()).toLowerCase()).contains(keyword)
                || aman(String.valueOf(obat.getHarga()).toLowerCase()).contains(keyword)
            ) {
                model.addRow(new Object[]{
                    obat.getIdObat(),
                    obat.getKodeObat(),
                    obat.getNamaObat(),
                    obat.getJenisObat(),
                    obat.getStok(),
                    obat.getHarga()
                });
            }
        }

        view.getTableObat().setModel(model);

        view.getTableObat().getColumnModel().getColumn(0).setPreferredWidth(50);
        view.getTableObat().getColumnModel().getColumn(1).setPreferredWidth(100);
        view.getTableObat().getColumnModel().getColumn(2).setPreferredWidth(220);
        view.getTableObat().getColumnModel().getColumn(3).setPreferredWidth(120);
        view.getTableObat().getColumnModel().getColumn(4).setPreferredWidth(80);
        view.getTableObat().getColumnModel().getColumn(5).setPreferredWidth(120);
    }

    private void simpanData() {
        String kodeObat = view.getTxtKodeObat().getText();
        String namaObat = view.getTxtNamaObat().getText();
        String jenisObat = view.getTxtJenisObat().getText();
        String stokText = view.getTxtStok().getText();
        String hargaText = view.getTxtHarga().getText();

        if (kodeObat.isEmpty() || namaObat.isEmpty() || jenisObat.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Kode obat, nama obat, dan jenis obat wajib diisi!");
            return;
        }

        int stok;
        double harga;

        try {
            stok = stokText.isEmpty() ? 0 : Integer.parseInt(stokText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Stok harus berupa angka bulat!");
            return;
        }

        try {
            harga = hargaText.isEmpty() ? 0 : Double.parseDouble(hargaText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Harga harus berupa angka!");
            return;
        }

        Obat obat = new Obat();
        obat.setKodeObat(kodeObat);
        obat.setNamaObat(namaObat);
        obat.setJenisObat(jenisObat);
        obat.setStok(stok);
        obat.setHarga(harga);

        boolean berhasil = obatDAO.insertObat(obat);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data obat berhasil disimpan.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data obat gagal disimpan.");
        }
    }

    private void ubahData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data obat yang ingin diubah!");
            return;
        }

        String stokText = view.getTxtStok().getText();
        String hargaText = view.getTxtHarga().getText();

        int stok;
        double harga;

        try {
            stok = stokText.isEmpty() ? 0 : Integer.parseInt(stokText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Stok harus berupa angka bulat!");
            return;
        }

        try {
            harga = hargaText.isEmpty() ? 0 : Double.parseDouble(hargaText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Harga harus berupa angka!");
            return;
        }

        Obat obat = new Obat();
        obat.setIdObat(Integer.parseInt(id));
        obat.setKodeObat(view.getTxtKodeObat().getText());
        obat.setNamaObat(view.getTxtNamaObat().getText());
        obat.setJenisObat(view.getTxtJenisObat().getText());
        obat.setStok(stok);
        obat.setHarga(harga);

        boolean berhasil = obatDAO.updateObat(obat);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data obat berhasil diubah.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data obat gagal diubah.");
        }
    }

    private void hapusData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data obat yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus data obat ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = obatDAO.deleteObat(Integer.parseInt(id));

            if (berhasil) {
                JOptionPane.showMessageDialog(view, "Data obat berhasil dihapus.");
                tampilData();
                bersihkanForm();
            } else {
                JOptionPane.showMessageDialog(view, "Data obat gagal dihapus.");
            }
        }
    }

    private void pilihDataTabel() {
        int baris = view.getTableObat().getSelectedRow();

        if (baris != -1) {
            view.getTxtId().setText(view.getTableObat().getValueAt(baris, 0).toString());
            view.getTxtKodeObat().setText(view.getTableObat().getValueAt(baris, 1).toString());
            view.getTxtNamaObat().setText(view.getTableObat().getValueAt(baris, 2).toString());
            view.getTxtJenisObat().setText(view.getTableObat().getValueAt(baris, 3).toString());
            view.getTxtStok().setText(view.getTableObat().getValueAt(baris, 4).toString());
            view.getTxtHarga().setText(view.getTableObat().getValueAt(baris, 5).toString());
        }
    }

    private void bersihkanForm() {
        view.getTxtId().setText("");
        view.getTxtKodeObat().setText("");
        view.getTxtNamaObat().setText("");
        view.getTxtJenisObat().setText("");
        view.getTxtStok().setText("");
        view.getTxtHarga().setText("");
        view.getTableObat().clearSelection();
    }
    
    private String aman(String teks) {
        return teks == null ? "" : teks.toLowerCase();
    }
}