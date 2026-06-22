package aplikasiklinik.dao;

import aplikasiklinik.config.Koneksi;
import aplikasiklinik.model.Pemeriksaan;
import aplikasiklinik.model.Resep;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ResepDAO {

    public List<Pemeriksaan> getPemeriksaanMenungguObat() {
        List<Pemeriksaan> list = new ArrayList<>();

        String sql = "SELECT pm.*, p.nama AS nama_pasien, d.nama_dokter "
                + "FROM pemeriksaan pm "
                + "JOIN pasien p ON pm.id_pasien = p.id_pasien "
                + "JOIN dokter d ON pm.id_dokter = d.id_dokter "
                + "WHERE pm.status = 'Menunggu Obat' "
                + "ORDER BY pm.id_pemeriksaan DESC";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {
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
            System.out.println("Error get pemeriksaan menunggu obat: " + e.getMessage());
        }

        return list;
    }

    public List<Resep> getAllResep() {
        List<Resep> list = new ArrayList<>();

        String sql = "SELECT r.*, pm.tanggal, p.nama AS nama_pasien, d.nama_dokter, "
                + "o.nama_obat, o.harga "
                + "FROM resep_obat r "
                + "JOIN pemeriksaan pm ON r.id_pemeriksaan = pm.id_pemeriksaan "
                + "JOIN pasien p ON pm.id_pasien = p.id_pasien "
                + "JOIN dokter d ON pm.id_dokter = d.id_dokter "
                + "JOIN obat o ON r.id_obat = o.id_obat "
                + "ORDER BY r.id_resep DESC";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {
            while (rs.next()) {
                Resep resep = new Resep();

                resep.setIdResep(rs.getInt("id_resep"));
                resep.setIdPemeriksaan(rs.getInt("id_pemeriksaan"));
                resep.setIdObat(rs.getInt("id_obat"));
                resep.setTanggal(rs.getString("tanggal"));
                resep.setNamaPasien(rs.getString("nama_pasien"));
                resep.setNamaDokter(rs.getString("nama_dokter"));
                resep.setNamaObat(rs.getString("nama_obat"));
                resep.setJumlah(rs.getInt("jumlah"));
                resep.setAturanPakai(rs.getString("aturan_pakai"));
                resep.setHargaObat(rs.getDouble("harga"));
                resep.setSubtotal(rs.getDouble("subtotal"));

                list.add(resep);
            }

        } catch (Exception e) {
            System.out.println("Error get data resep: " + e.getMessage());
        }

        return list;
    }

    public boolean insertResep(Resep resep) {
        Connection conn = null;

        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            String sqlInsert = "INSERT INTO resep_obat "
                    + "(id_pemeriksaan, id_obat, jumlah, aturan_pakai, subtotal) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pstInsert = conn.prepareStatement(sqlInsert);
            pstInsert.setInt(1, resep.getIdPemeriksaan());
            pstInsert.setInt(2, resep.getIdObat());
            pstInsert.setInt(3, resep.getJumlah());
            pstInsert.setString(4, resep.getAturanPakai());
            pstInsert.setDouble(5, resep.getSubtotal());
            pstInsert.executeUpdate();

            String sqlUpdateStok = "UPDATE obat SET stok = stok - ? WHERE id_obat = ? AND stok >= ?";
            PreparedStatement pstStok = conn.prepareStatement(sqlUpdateStok);
            pstStok.setInt(1, resep.getJumlah());
            pstStok.setInt(2, resep.getIdObat());
            pstStok.setInt(3, resep.getJumlah());

            int stokUpdated = pstStok.executeUpdate();

            if (stokUpdated == 0) {
                conn.rollback();
                return false;
            }

            String sqlUpdateBiaya = "UPDATE pemeriksaan SET biaya = biaya + ? WHERE id_pemeriksaan = ?";
            PreparedStatement pstBiaya = conn.prepareStatement(sqlUpdateBiaya);
            pstBiaya.setDouble(1, resep.getSubtotal());
            pstBiaya.setInt(2, resep.getIdPemeriksaan());
            pstBiaya.executeUpdate();

            String sqlUpdateStatus = "UPDATE pemeriksaan SET status = 'Selesai' WHERE id_pemeriksaan = ?";
            PreparedStatement pstStatus = conn.prepareStatement(sqlUpdateStatus);
            pstStatus.setInt(1, resep.getIdPemeriksaan());
            pstStatus.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error insert resep: " + e.getMessage());

            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Error rollback resep: " + ex.getMessage());
            }

            return false;

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Error close koneksi resep: " + e.getMessage());
            }
        }
    }

    public boolean deleteResep(int idResep) {
        Connection conn = null;

        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            int idObat = 0;
            int jumlah = 0;
            int idPemeriksaan = 0;
            double subtotal = 0;

            String sqlGet = "SELECT id_obat, jumlah, id_pemeriksaan, subtotal FROM resep_obat WHERE id_resep = ?";
            PreparedStatement pstGet = conn.prepareStatement(sqlGet);
            pstGet.setInt(1, idResep);
            ResultSet rs = pstGet.executeQuery();

            if (rs.next()) {
                idObat = rs.getInt("id_obat");
                jumlah = rs.getInt("jumlah");
                idPemeriksaan = rs.getInt("id_pemeriksaan");
                subtotal = rs.getDouble("subtotal");
            } else {
                conn.rollback();
                return false;
            }

            String sqlDelete = "DELETE FROM resep_obat WHERE id_resep = ?";
            PreparedStatement pstDelete = conn.prepareStatement(sqlDelete);
            pstDelete.setInt(1, idResep);
            pstDelete.executeUpdate();

            String sqlRestoreStok = "UPDATE obat SET stok = stok + ? WHERE id_obat = ?";
            PreparedStatement pstStok = conn.prepareStatement(sqlRestoreStok);
            pstStok.setInt(1, jumlah);
            pstStok.setInt(2, idObat);
            pstStok.executeUpdate();

            String sqlKurangiBiaya = "UPDATE pemeriksaan SET biaya = biaya - ? WHERE id_pemeriksaan = ?";
            PreparedStatement pstBiaya = conn.prepareStatement(sqlKurangiBiaya);
            pstBiaya.setDouble(1, subtotal);
            pstBiaya.setInt(2, idPemeriksaan);
            pstBiaya.executeUpdate();

            String sqlStatus = "UPDATE pemeriksaan SET status = 'Menunggu Obat' WHERE id_pemeriksaan = ?";
            PreparedStatement pstStatus = conn.prepareStatement(sqlStatus);
            pstStatus.setInt(1, idPemeriksaan);
            pstStatus.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error delete resep: " + e.getMessage());

            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Error rollback delete resep: " + ex.getMessage());
            }

            return false;

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Error close koneksi delete resep: " + e.getMessage());
            }
        }
    }
}