package aplikasiklinik.dao;

import aplikasiklinik.config.Koneksi;
import aplikasiklinik.model.Pasien;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PasienDAO {

    public List<Pasien> getAllPasien() {
        List<Pasien> list = new ArrayList<>();

        String sql = "SELECT * FROM pasien ORDER BY id_pasien DESC";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {
            while (rs.next()) {
                Pasien pasien = new Pasien();

                pasien.setIdPasien(rs.getInt("id_pasien"));
                pasien.setNik(rs.getString("nik"));
                pasien.setNama(rs.getString("nama"));
                pasien.setJenisKelamin(rs.getString("jenis_kelamin"));
                pasien.setAlamat(rs.getString("alamat"));
                pasien.setNoHp(rs.getString("no_hp"));

                list.add(pasien);
            }

        } catch (Exception e) {
            System.out.println("Error get data pasien: " + e.getMessage());
        }

        return list;
    }

    public boolean insertPasien(Pasien pasien) {
        String sql = "INSERT INTO pasien (nik, nama, jenis_kelamin, alamat, no_hp) VALUES (?, ?, ?, ?, ?)";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, pasien.getNik());
            pst.setString(2, pasien.getNama());
            pst.setString(3, pasien.getJenisKelamin());
            pst.setString(4, pasien.getAlamat());
            pst.setString(5, pasien.getNoHp());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error insert pasien: " + e.getMessage());
            return false;
        }
    }

    public boolean updatePasien(Pasien pasien) {
        String sql = "UPDATE pasien SET nik = ?, nama = ?, jenis_kelamin = ?, alamat = ?, no_hp = ? WHERE id_pasien = ?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, pasien.getNik());
            pst.setString(2, pasien.getNama());
            pst.setString(3, pasien.getJenisKelamin());
            pst.setString(4, pasien.getAlamat());
            pst.setString(5, pasien.getNoHp());
            pst.setInt(6, pasien.getIdPasien());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error update pasien: " + e.getMessage());
            return false;
        }
    }

    public boolean deletePasien(int idPasien) {
        String sql = "DELETE FROM pasien WHERE id_pasien = ?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setInt(1, idPasien);

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error delete pasien: " + e.getMessage());
            return false;
        }
    }
}