package aplikasiklinik.dao;

import aplikasiklinik.config.Koneksi;
import aplikasiklinik.model.Pemeriksaan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LaporanPemeriksaanDAO {

    public List<Pemeriksaan> getLaporanPemeriksaan(String tanggalDari, String tanggalSampai, String status) {
        List<Pemeriksaan> list = new ArrayList<>();

        String sql = "SELECT pm.*, p.nama AS nama_pasien, d.nama_dokter "
                + "FROM pemeriksaan pm "
                + "JOIN pasien p ON pm.id_pasien = p.id_pasien "
                + "JOIN dokter d ON pm.id_dokter = d.id_dokter "
                + "WHERE 1=1 ";

        if (tanggalDari != null && !tanggalDari.trim().isEmpty()) {
            sql += "AND pm.tanggal >= ? ";
        }

        if (tanggalSampai != null && !tanggalSampai.trim().isEmpty()) {
            sql += "AND pm.tanggal <= ? ";
        }

        if (status != null && !status.equals("Semua Status")) {
            sql += "AND pm.status = ? ";
        }

        sql += "ORDER BY pm.tanggal DESC, pm.id_pemeriksaan DESC";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            int index = 1;

            if (tanggalDari != null && !tanggalDari.trim().isEmpty()) {
                pst.setString(index++, tanggalDari);
            }

            if (tanggalSampai != null && !tanggalSampai.trim().isEmpty()) {
                pst.setString(index++, tanggalSampai);
            }

            if (status != null && !status.equals("Semua Status")) {
                pst.setString(index++, status);
            }

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Pemeriksaan pemeriksaan = new Pemeriksaan();

                pemeriksaan.setIdPemeriksaan(rs.getInt("id_pemeriksaan"));
                pemeriksaan.setTanggal(rs.getString("tanggal"));
                pemeriksaan.setIdPasien(rs.getInt("id_pasien"));
                pemeriksaan.setIdDokter(rs.getInt("id_dokter"));
                pemeriksaan.setNamaPasien(rs.getString("nama_pasien"));
                pemeriksaan.setNamaDokter(rs.getString("nama_dokter"));
                pemeriksaan.setKeluhan(rs.getString("keluhan"));
                pemeriksaan.setDiagnosa(rs.getString("diagnosa"));
                pemeriksaan.setTindakan(rs.getString("tindakan"));
                pemeriksaan.setBiaya(rs.getDouble("biaya"));
                pemeriksaan.setStatus(rs.getString("status"));

                list.add(pemeriksaan);
            }

        } catch (Exception e) {
            System.out.println("Error laporan pemeriksaan: " + e.getMessage());
        }

        return list;
    }
}