package aplikasiklinik.controller;

import aplikasiklinik.dao.DokterDAO;
import aplikasiklinik.dao.PasienDAO;
import aplikasiklinik.dao.PemeriksaanDAO;
import aplikasiklinik.model.Dokter;
import aplikasiklinik.model.Pasien;
import aplikasiklinik.model.Pemeriksaan;
import aplikasiklinik.view.PemeriksaanPanel;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class PemeriksaanController {

    private PemeriksaanPanel view;
    private PemeriksaanDAO pemeriksaanDAO;
    private PasienDAO pasienDAO;
    private DokterDAO dokterDAO;

    private List<Pemeriksaan> listPemeriksaan = new ArrayList<>();

    public PemeriksaanController(PemeriksaanPanel view) {
        this.view = view;
        this.pemeriksaanDAO = new PemeriksaanDAO();
        this.pasienDAO = new PasienDAO();
        this.dokterDAO = new DokterDAO();

        loadComboPasien();
        loadComboDokter();
        tampilData();

        this.view.getBtnSimpan().addActionListener(e -> simpanData());
        this.view.getBtnUbah().addActionListener(e -> ubahData());
        this.view.getBtnHapus().addActionListener(e -> hapusData());
        this.view.getBtnBersih().addActionListener(e -> bersihkanForm());
        this.view.getBtnUbahStatus().addActionListener(e -> ubahStatus());
        this.view.getBtnKembali().addActionListener(e -> view.kembaliKeDashboard());

        this.view.getTablePemeriksaan().addMouseListener(new java.awt.event.MouseAdapter() {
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

    private void loadComboPasien() {
        view.getCmbPasien().removeAllItems();

        for (Pasien pasien : pasienDAO.getAllPasien()) {
            view.getCmbPasien().addItem(pasien);
        }
    }

    private void loadComboDokter() {
        view.getCmbDokter().removeAllItems();

        for (Dokter dokter : dokterDAO.getAllDokter()) {
            view.getCmbDokter().addItem(dokter);
        }
    }

    private void tampilData() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Tanggal");
        model.addColumn("Pasien");
        model.addColumn("Dokter");
        model.addColumn("Keluhan");
        model.addColumn("Diagnosa");
        model.addColumn("Tindakan");
        model.addColumn("Biaya");
        model.addColumn("Status");

        String keyword = "";

        if (view.getTxtCari() != null) {
            keyword = view.getTxtCari().getText().toLowerCase();
        }

        List<Pemeriksaan> semuaPemeriksaan = pemeriksaanDAO.getAllPemeriksaan();
        listPemeriksaan = new ArrayList<>();

        for (Pemeriksaan pemeriksaan : semuaPemeriksaan) {
            if (
                String.valueOf(pemeriksaan.getIdPemeriksaan()).toLowerCase().contains(keyword)
                || aman(pemeriksaan.getTanggal().toLowerCase()).contains(keyword)
                || aman(pemeriksaan.getNamaPasien().toLowerCase()).contains(keyword)
                || aman(pemeriksaan.getNamaDokter().toLowerCase()).contains(keyword)
                || aman(pemeriksaan.getKeluhan().toLowerCase()).contains(keyword)
                || aman(pemeriksaan.getDiagnosa().toLowerCase()).contains(keyword)
                || aman(pemeriksaan.getTindakan().toLowerCase()).contains(keyword)
                || aman(String.valueOf(pemeriksaan.getBiaya()).toLowerCase()).contains(keyword)
                || aman(pemeriksaan.getStatus().toLowerCase()).contains(keyword)
            ) {
                listPemeriksaan.add(pemeriksaan);

                model.addRow(new Object[]{
                    pemeriksaan.getIdPemeriksaan(),
                    pemeriksaan.getTanggal(),
                    pemeriksaan.getNamaPasien(),
                    pemeriksaan.getNamaDokter(),
                    pemeriksaan.getKeluhan(),
                    pemeriksaan.getDiagnosa(),
                    pemeriksaan.getTindakan(),
                    pemeriksaan.getBiaya(),
                    pemeriksaan.getStatus()
                });
            }
        }

        view.getTablePemeriksaan().setModel(model);

        view.getTablePemeriksaan().getColumnModel().getColumn(0).setPreferredWidth(40);
        view.getTablePemeriksaan().getColumnModel().getColumn(1).setPreferredWidth(90);
        view.getTablePemeriksaan().getColumnModel().getColumn(2).setPreferredWidth(130);
        view.getTablePemeriksaan().getColumnModel().getColumn(3).setPreferredWidth(130);
        view.getTablePemeriksaan().getColumnModel().getColumn(8).setPreferredWidth(130);
    }

    private void simpanData() {
        if (view.getCmbPasien().getSelectedItem() == null || view.getCmbDokter().getSelectedItem() == null) {
            JOptionPane.showMessageDialog(view, "Data pasien dan dokter harus tersedia terlebih dahulu!");
            return;
        }

        String tanggal = view.getTxtTanggal().getText();
        String keluhan = view.getTxtKeluhan().getText();
        String diagnosa = view.getTxtDiagnosa().getText();
        String tindakan = view.getTxtTindakan().getText();
        String biayaText = view.getTxtBiaya().getText();

        if (tanggal.isEmpty() || keluhan.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Tanggal dan keluhan wajib diisi!");
            return;
        }

        double biaya = 0;

        try {
            biaya = biayaText.isEmpty() ? 0 : Double.parseDouble(biayaText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Biaya harus berupa angka!");
            return;
        }

        Pasien pasien = (Pasien) view.getCmbPasien().getSelectedItem();
        Dokter dokter = (Dokter) view.getCmbDokter().getSelectedItem();

        Pemeriksaan pemeriksaan = new Pemeriksaan();
        pemeriksaan.setTanggal(tanggal);
        pemeriksaan.setIdPasien(pasien.getIdPasien());
        pemeriksaan.setIdDokter(dokter.getIdDokter());
        pemeriksaan.setKeluhan(keluhan);
        pemeriksaan.setDiagnosa(diagnosa);
        pemeriksaan.setTindakan(tindakan);
        pemeriksaan.setBiaya(biaya);
        pemeriksaan.setStatus("Sedang Menunggu");

        boolean berhasil = pemeriksaanDAO.insertPemeriksaan(pemeriksaan);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data pemeriksaan berhasil disimpan dengan status Sedang Menunggu.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data pemeriksaan gagal disimpan.");
        }
    }

    private void ubahData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data pemeriksaan yang ingin diubah!");
            return;
        }

        String tanggal = view.getTxtTanggal().getText();
        String biayaText = view.getTxtBiaya().getText();

        if (tanggal.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Tanggal wajib diisi!");
            return;
        }

        double biaya = 0;

        try {
            biaya = biayaText.isEmpty() ? 0 : Double.parseDouble(biayaText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Biaya harus berupa angka!");
            return;
        }

        Pasien pasien = (Pasien) view.getCmbPasien().getSelectedItem();
        Dokter dokter = (Dokter) view.getCmbDokter().getSelectedItem();

        Pemeriksaan pemeriksaan = new Pemeriksaan();
        pemeriksaan.setIdPemeriksaan(Integer.parseInt(id));
        pemeriksaan.setTanggal(tanggal);
        pemeriksaan.setIdPasien(pasien.getIdPasien());
        pemeriksaan.setIdDokter(dokter.getIdDokter());
        pemeriksaan.setKeluhan(view.getTxtKeluhan().getText());
        pemeriksaan.setDiagnosa(view.getTxtDiagnosa().getText());
        pemeriksaan.setTindakan(view.getTxtTindakan().getText());
        pemeriksaan.setBiaya(biaya);

        boolean berhasil = pemeriksaanDAO.updatePemeriksaan(pemeriksaan);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Data pemeriksaan berhasil diubah.");
            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Data pemeriksaan gagal diubah.");
        }
    }

    private void ubahStatus() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data pemeriksaan yang ingin diubah statusnya!");
            return;
        }

        String statusSekarang = view.getCmbStatus().getSelectedItem().toString();
        String statusBerikutnya = getStatusBerikutnya(statusSekarang);

        if (statusBerikutnya == null) {
            JOptionPane.showMessageDialog(view, "Status pemeriksaan sudah selesai.");
            return;
        }

        boolean berhasil = pemeriksaanDAO.updateStatus(Integer.parseInt(id), statusBerikutnya);

        if (berhasil) {
            JOptionPane.showMessageDialog(view, "Status berhasil diubah dari "
                    + statusSekarang + " menjadi " + statusBerikutnya + ".");

            tampilData();
            bersihkanForm();
        } else {
            JOptionPane.showMessageDialog(view, "Status pemeriksaan gagal diubah.");
        }
    }
    
    private String getStatusBerikutnya(String statusSekarang) {
        switch (statusSekarang) {
            case "Sedang Menunggu":
                return "Sedang Diperiksa";

            case "Sedang Diperiksa":
                return "Menunggu Obat";

            case "Menunggu Obat":
                return "Selesai";

            case "Selesai":
                return null;

            default:
                return "Sedang Menunggu";
        }
    }

    private void hapusData() {
        String id = view.getTxtId().getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Pilih data pemeriksaan yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Yakin ingin menghapus data pemeriksaan ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = pemeriksaanDAO.deletePemeriksaan(Integer.parseInt(id));

            if (berhasil) {
                JOptionPane.showMessageDialog(view, "Data pemeriksaan berhasil dihapus.");
                tampilData();
                bersihkanForm();
            } else {
                JOptionPane.showMessageDialog(view, "Data pemeriksaan gagal dihapus.");
            }
        }
    }

    private void pilihDataTabel() {
        int baris = view.getTablePemeriksaan().getSelectedRow();

        if (baris != -1 && baris < listPemeriksaan.size()) {
            Pemeriksaan pemeriksaan = listPemeriksaan.get(baris);

            view.getTxtId().setText(String.valueOf(pemeriksaan.getIdPemeriksaan()));
            view.getTxtTanggal().setText(pemeriksaan.getTanggal());
            view.getTxtKeluhan().setText(pemeriksaan.getKeluhan());
            view.getTxtDiagnosa().setText(pemeriksaan.getDiagnosa());
            view.getTxtTindakan().setText(pemeriksaan.getTindakan());
            view.getTxtBiaya().setText(String.valueOf(pemeriksaan.getBiaya()));
            view.getCmbStatus().setSelectedItem(pemeriksaan.getStatus());

            pilihPasienById(pemeriksaan.getIdPasien());
            pilihDokterById(pemeriksaan.getIdDokter());
        }
    }

    private void pilihPasienById(int idPasien) {
        for (int i = 0; i < view.getCmbPasien().getItemCount(); i++) {
            Pasien pasien = view.getCmbPasien().getItemAt(i);

            if (pasien.getIdPasien() == idPasien) {
                view.getCmbPasien().setSelectedIndex(i);
                break;
            }
        }
    }

    private void pilihDokterById(int idDokter) {
        for (int i = 0; i < view.getCmbDokter().getItemCount(); i++) {
            Dokter dokter = view.getCmbDokter().getItemAt(i);

            if (dokter.getIdDokter() == idDokter) {
                view.getCmbDokter().setSelectedIndex(i);
                break;
            }
        }
    }

    private void bersihkanForm() {
        view.getTxtId().setText("");
        view.getTxtTanggal().setText("");
        view.getTxtKeluhan().setText("");
        view.getTxtDiagnosa().setText("");
        view.getTxtTindakan().setText("");
        view.getTxtBiaya().setText("");
        view.getCmbStatus().setSelectedIndex(0);

        if (view.getCmbPasien().getItemCount() > 0) {
            view.getCmbPasien().setSelectedIndex(0);
        }

        if (view.getCmbDokter().getItemCount() > 0) {
            view.getCmbDokter().setSelectedIndex(0);
        }

        view.getTablePemeriksaan().clearSelection();
    }
    
    private String aman(String teks) {

        return teks == null ? "" : teks.toLowerCase();

    }
}