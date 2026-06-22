package aplikasiklinik.controller;

import aplikasiklinik.dao.LaporanPemeriksaanDAO;
import aplikasiklinik.model.Pemeriksaan;
import aplikasiklinik.view.LaporanPemeriksaanPanel;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class LaporanPemeriksaanController {

    private LaporanPemeriksaanPanel view;
    private LaporanPemeriksaanDAO laporanDAO;

    private List<Pemeriksaan> listLaporan = new ArrayList<>();

    public LaporanPemeriksaanController(LaporanPemeriksaanPanel view) {
        this.view = view;
        this.laporanDAO = new LaporanPemeriksaanDAO();

        tampilData();

        this.view.getBtnFilter().addActionListener(e -> tampilData());
        this.view.getBtnReset().addActionListener(e -> resetFilter());
        this.view.getBtnCetak().addActionListener(e -> cetakLaporan());
        this.view.getBtnKembali().addActionListener(e -> view.kembaliKeDashboard());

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

    public void refreshData() {
        tampilData();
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

        String tanggalDari = view.getTxtTanggalDari().getText();
        String tanggalSampai = view.getTxtTanggalSampai().getText();
        String status = view.getCmbStatus().getSelectedItem().toString();
        String keyword = aman(view.getTxtCari().getText());

        List<Pemeriksaan> semuaData = laporanDAO.getLaporanPemeriksaan(tanggalDari, tanggalSampai, status);
        listLaporan = new ArrayList<>();

        for (Pemeriksaan pemeriksaan : semuaData) {
            if (
                String.valueOf(pemeriksaan.getIdPemeriksaan()).contains(keyword)
                || aman(pemeriksaan.getTanggal()).contains(keyword)
                || aman(pemeriksaan.getNamaPasien()).contains(keyword)
                || aman(pemeriksaan.getNamaDokter()).contains(keyword)
                || aman(pemeriksaan.getKeluhan()).contains(keyword)
                || aman(pemeriksaan.getDiagnosa()).contains(keyword)
                || aman(pemeriksaan.getTindakan()).contains(keyword)
                || String.valueOf(pemeriksaan.getBiaya()).contains(keyword)
                || aman(pemeriksaan.getStatus()).contains(keyword)
            ) {
                listLaporan.add(pemeriksaan);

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

        view.getTableLaporan().setModel(model);

        view.getTableLaporan().getColumnModel().getColumn(0).setPreferredWidth(40);
        view.getTableLaporan().getColumnModel().getColumn(1).setPreferredWidth(90);
        view.getTableLaporan().getColumnModel().getColumn(2).setPreferredWidth(130);
        view.getTableLaporan().getColumnModel().getColumn(3).setPreferredWidth(130);
        view.getTableLaporan().getColumnModel().getColumn(7).setPreferredWidth(100);
        view.getTableLaporan().getColumnModel().getColumn(8).setPreferredWidth(130);
    }

    private void resetFilter() {
        view.getTxtTanggalDari().setText("");
        view.getTxtTanggalSampai().setText("");
        view.getTxtCari().setText("");
        view.getCmbStatus().setSelectedIndex(0);

        tampilData();
    }

    private void cetakLaporan() {
        try {
            MessageFormat header = new MessageFormat("Laporan Pemeriksaan Pasien");
            MessageFormat footer = new MessageFormat("Halaman {0}");

            boolean berhasil = view.getTableLaporan().print(
                    JTable.PrintMode.FIT_WIDTH,
                    header,
                    footer
            );

            if (berhasil) {
                JOptionPane.showMessageDialog(view, "Laporan berhasil dicetak.");
            } else {
                JOptionPane.showMessageDialog(view, "Cetak laporan dibatalkan.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Gagal mencetak laporan: " + e.getMessage());
        }
    }

    private String aman(String teks) {
        return teks == null ? "" : teks.toLowerCase();
    }
}