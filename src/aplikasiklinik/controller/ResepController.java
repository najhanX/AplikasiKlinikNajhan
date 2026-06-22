package aplikasiklinik.controller;

import aplikasiklinik.dao.ObatDAO;
import aplikasiklinik.dao.ResepDAO;
import aplikasiklinik.model.Obat;
import aplikasiklinik.model.Pemeriksaan;
import aplikasiklinik.model.Resep;
import aplikasiklinik.view.ResepPanel;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class ResepController {

    private ResepPanel view;
    private ResepDAO resepDAO;
    private ObatDAO obatDAO;

    private List<Resep> listResep = new ArrayList<>();

    public ResepController(ResepPanel view) {
        this.view = view;
        this.resepDAO = new ResepDAO();
        this.obatDAO = new ObatDAO();

        loadComboPemeriksaan();
        loadComboObat();
        tampilData();
        hitungSubtotal();

        this.view.getBtnSimpan().addActionListener(e -> simpanData());
        this.view.getBtnHitung().addActionListener(e -> hitungSubtotal());
        this.view.getBtnRefresh().addActionListener(e -> {
            refreshData();
            JOptionPane.showMessageDialog(view, "Data resep berhasil diperbarui.");
        });
        this.view.getBtnHapus().addActionListener(e -> hapusData());
        this.view.getBtnBersih().addActionListener(e -> bersihkanForm());
        this.view.getBtnKembali().addActionListener(e -> view.kembaliKeDashboard());

        this.view.getCmbObat().addActionListener(e -> hitungSubtotal());

        this.view.getTxtJumlah().getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                hitungSubtotal();
            }

            public void removeUpdate(DocumentEvent e) {
                hitungSubtotal();
            }

            public void changedUpdate(DocumentEvent e) {
                hitungSubtotal();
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

        this.view.getTableResep().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pilihDataTabel();
            }
        });
    }

    public void refreshData() {
        loadComboPemeriksaan();
        loadComboObat();
        tampilData();
        hitungSubtotal();
    }

    private void loadComboPemeriksaan() {
        view.getCmbPemeriksaan().removeAllItems();

        for (Pemeriksaan pemeriksaan : resepDAO.getPemeriksaanMenungguObat()) {
            view.getCmbPemeriksaan().addItem(pemeriksaan);
        }
    }

    private void loadComboObat() {
        view.getCmbObat().removeAllItems();

        for (Obat obat : obatDAO.getAllObat()) {
            view.getCmbObat().addItem(obat);
        }
    }

    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Tanggal");
        model.addColumn("Pasien");
        model.addColumn("Dokter");
        model.addColumn("Obat");
        model.addColumn("Jumlah");
        model.addColumn("Aturan Pakai");
        model.addColumn("Subtotal");

        String keyword = "";

        if (view.getTxtCari() != null) {
            keyword = aman(view.getTxtCari().getText());
        }

        List<Resep> semuaResep = resepDAO.getAllResep();
        listResep = new ArrayList<>();

        for (Resep resep : semuaResep) {
            if (
                String.valueOf(resep.getIdResep()).contains(keyword)
                || aman(resep.getTanggal()).contains(keyword)
                || aman(resep.getNamaPasien()).contains(keyword)
                || aman(resep.getNamaDokter()).contains(keyword)
                || aman(resep.getNamaObat()).contains(keyword)
                || String.valueOf(resep.getJumlah()).contains(keyword)
                || aman(resep.getAturanPakai()).contains(keyword)
                || String.valueOf(resep.getSubtotal()).contains(keyword)
            ) {
                listResep.add(resep);

                model.addRow(new Object[]{
                    resep.getIdResep(),
                    resep.getTanggal(),
                    resep.getNamaPasien(),
                    resep.getNamaDokter(),
                    resep.getNamaObat(),
                    resep.getJumlah(),
                    resep.getAturanPakai(),
                    resep.getSubtotal()
                });
            }
        }

        view.getTableResep().setModel(model);

        view.getTableResep().getColumnModel().getColumn(0).setPreferredWidth(40);
        view.getTableResep().getColumnModel().getColumn(1).setPreferredWidth(90);
        view.getTableResep().getColumnModel().getColumn(2).setPreferredWidth(130);
        view.getTableResep().getColumnModel().getColumn(3).setPreferredWidth(130);
        view.getTableResep().getColumnModel().getColumn(4).setPreferredWidth(150);
        view.getTableResep().getColumnModel().getColumn(6).setPreferredWidth(150);
    }

    private void simpanData() {
        if (view.getCmbPemeriksaan().getSelectedItem() == null) {
            JOptionPane.showMessageDialog(view, "Tidak ada pemeriksaan dengan status Menunggu Obat.");
            return;
        }

        if (view.getCmbObat().getSelectedItem() == null) {
            JOptionPane.showMessageDialog(view, "Data obat belum tersedia.");
            return;
        }

        String jumlahText = view.getTxtJumlah().getText();
        String aturanPakai = view.getTxtAturanPakai().getText();

        if (jumlahText.isEmpty() || aturanPakai.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Jumlah dan aturan pakai wajib diisi!");
            return;
        }

        int jumlah;

        try {
            jumlah = Integer.parseInt(jumlahText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Jumlah harus berupa angka bulat!");
            return;
        }

        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(view, "Jumlah obat harus lebih dari 0!");
            return;
        }

        Pemeriksaan pemeriksaan = (Pemeriksaan) view.getCmbPemeriksaan().getSelectedItem();
        Obat obat = (Obat) view.getCmbObat().getSelectedItem();

        if (jumlah > obat.getStok()) {
            JOptionPane.showMessageDialog(view, "Stok obat tidak cukup. Stok tersedia: " + obat.getStok());
            return;
        }

        double subtotal = obat.getHarga() * jumlah;

        Resep resep = new Resep();
        resep.setIdPemeriksaan(pemeriksaan.getIdPemeriksaan());
        resep.setIdObat(obat.getIdObat());
        resep.setJumlah(jumlah);
        resep.setAturanPakai(aturanPakai);
        resep.setSubtotal(subtotal);

        boolean berhasil = resepDAO.insertResep(resep);

        if (berhasil) {
            JOptionPane.showMessageDialog(view,
                    "Resep berhasil disimpan.\n"
                    + "Stok obat otomatis berkurang.\n"
                    + "Status pemeriksaan menjadi Selesai.");

            loadComboPemeriksaan();
            loadComboObat();
            tampilData();
            bersihkanForm();

        } else {
            JOptionPane.showMessageDialog(view, "Resep gagal disimpan. Pastikan stok obat masih cukup.");
        }
    }

    private void hapusData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data resep yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus resep ini?\nStok obat akan dikembalikan.",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = resepDAO.deleteResep(Integer.parseInt(id));

            if (berhasil) {
                JOptionPane.showMessageDialog(view,
                        "Resep berhasil dihapus.\n"
                        + "Stok obat dikembalikan.\n"
                        + "Status pemeriksaan kembali menjadi Menunggu Obat.");

                loadComboPemeriksaan();
                loadComboObat();
                tampilData();
                bersihkanForm();

            } else {
                JOptionPane.showMessageDialog(view, "Resep gagal dihapus.");
            }
        }
    }

    private void hitungSubtotal() {
        if (view.getCmbObat().getSelectedItem() == null) {
            view.getTxtHarga().setText("");
            view.getTxtSubtotal().setText("");
            return;
        }

        Obat obat = (Obat) view.getCmbObat().getSelectedItem();
        view.getTxtHarga().setText(String.valueOf(obat.getHarga()));

        String jumlahText = view.getTxtJumlah().getText();

        if (jumlahText.isEmpty()) {
            view.getTxtSubtotal().setText("0");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahText);
            double subtotal = obat.getHarga() * jumlah;

            view.getTxtSubtotal().setText(String.valueOf(subtotal));

        } catch (Exception e) {
            view.getTxtSubtotal().setText("0");
        }
    }

    private void pilihDataTabel() {
        int baris = view.getTableResep().getSelectedRow();

        if (baris != -1 && baris < listResep.size()) {
            Resep resep = listResep.get(baris);

            view.getTxtId().setText(String.valueOf(resep.getIdResep()));
            view.getTxtJumlah().setText(String.valueOf(resep.getJumlah()));
            view.getTxtAturanPakai().setText(resep.getAturanPakai());
            view.getTxtHarga().setText(String.valueOf(resep.getHargaObat()));
            view.getTxtSubtotal().setText(String.valueOf(resep.getSubtotal()));
        }
    }

    private void bersihkanForm() {
        view.getTxtId().setText("");
        view.getTxtJumlah().setText("");
        view.getTxtAturanPakai().setText("");
        view.getTxtHarga().setText("");
        view.getTxtSubtotal().setText("");

        if (view.getCmbPemeriksaan().getItemCount() > 0) {
            view.getCmbPemeriksaan().setSelectedIndex(0);
        }

        if (view.getCmbObat().getItemCount() > 0) {
            view.getCmbObat().setSelectedIndex(0);
        }

        view.getTableResep().clearSelection();
        hitungSubtotal();
    }

    private String aman(String teks) {
        return teks == null ? "" : teks.toLowerCase();
    }
}