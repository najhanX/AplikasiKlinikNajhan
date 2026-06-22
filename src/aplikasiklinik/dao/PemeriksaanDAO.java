package aplikasiklinik.dao;

import aplikasiklinik.config.Koneksi;
import aplikasiklinik.model.Pemeriksaan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PemeriksaanDAO {

    public List<Pemeriksaan> getAllPemeriksaan() {
        List<Pemeriksaan> list = new ArrayList<>();

        String sql = "SELECT pm.*, p.nama AS nama_pasien, d.nama_dokter "
                + "FROM pemeriksaan pm "
                + "JOIN pasien p ON pm.id_pasien = p.id_pasien "
                + "JOIN dokter d ON pm.id_dokter = d.id_dokter "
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
            System.out.println("Error get data pemeriksaan: " + e.getMessage());
        }

        return list;
    }

    public boolean insertPemeriksaan(Pemeriksaan pemeriksaan) {
        String sql = "INSERT INTO pemeriksaan "
                + "(tanggal, id_pasien, id_dokter, keluhan, diagnosa, tindakan, biaya, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, pemeriksaan.getTanggal());
            pst.setInt(2, pemeriksaan.getIdPasien());
            pst.setInt(3, pemeriksaan.getIdDokter());
            pst.setString(4, pemeriksaan.getKeluhan());
            pst.setString(5, pemeriksaan.getDiagnosa());
            pst.setString(6, pemeriksaan.getTindakan());
            pst.setDouble(7, pemeriksaan.getBiaya());
            pst.setString(8, "Sedang Menunggu");

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error insert pemeriksaan: " + e.getMessage());
            return false;
        }
    }

    public boolean updatePemeriksaan(Pemeriksaan pemeriksaan) {
        String sql = "UPDATE pemeriksaan SET tanggal=?, id_pasien=?, id_dokter=?, "
                + "keluhan=?, diagnosa=?, tindakan=?, biaya=? "
                + "WHERE id_pemeriksaan=?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, pemeriksaan.getTanggal());
            pst.setInt(2, pemeriksaan.getIdPasien());
            pst.setInt(3, pemeriksaan.getIdDokter());
            pst.setString(4, pemeriksaan.getKeluhan());
            pst.setString(5, pemeriksaan.getDiagnosa());
            pst.setString(6, pemeriksaan.getTindakan());
            pst.setDouble(7, pemeriksaan.getBiaya());
            pst.setInt(8, pemeriksaan.getIdPemeriksaan());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error update pemeriksaan: " + e.getMessage());
            return false;
        }
    }

    public boolean updateStatus(int idPemeriksaan, String status) {
        String sql = "UPDATE pemeriksaan SET status=? WHERE id_pemeriksaan=?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, status);
            pst.setInt(2, idPemeriksaan);

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error update status pemeriksaan: " + e.getMessage());
            return false;
        }
    }

    public boolean deletePemeriksaan(int idPemeriksaan) {
        String sql = "DELETE FROM pemeriksaan WHERE id_pemeriksaan=?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setInt(1, idPemeriksaan);

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error delete pemeriksaan: " + e.getMessage());
            return false;
        }
    }
}