package aplikasiklinik.dao;

import aplikasiklinik.config.Koneksi;
import aplikasiklinik.model.Dokter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DokterDAO {

    public List<Dokter> getAllDokter() {
        List<Dokter> list = new ArrayList<>();

        String sql = "SELECT * FROM dokter ORDER BY id_dokter DESC";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {
            while (rs.next()) {
                Dokter dokter = new Dokter();

                dokter.setIdDokter(rs.getInt("id_dokter"));
                dokter.setKodeDokter(rs.getString("kode_dokter"));
                dokter.setNamaDokter(rs.getString("nama_dokter"));
                dokter.setSpesialis(rs.getString("spesialis"));
                dokter.setNoHp(rs.getString("no_hp"));
                dokter.setAlamat(rs.getString("alamat"));

                list.add(dokter);
            }

        } catch (Exception e) {
            System.out.println("Error get data dokter: " + e.getMessage());
        }

        return list;
    }

    public boolean insertDokter(Dokter dokter) {
        String sql = "INSERT INTO dokter (kode_dokter, nama_dokter, spesialis, no_hp, alamat) VALUES (?, ?, ?, ?, ?)";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, dokter.getKodeDokter());
            pst.setString(2, dokter.getNamaDokter());
            pst.setString(3, dokter.getSpesialis());
            pst.setString(4, dokter.getNoHp());
            pst.setString(5, dokter.getAlamat());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error insert dokter: " + e.getMessage());
            return false;
        }
    }

    public boolean updateDokter(Dokter dokter) {
        String sql = "UPDATE dokter SET kode_dokter = ?, nama_dokter = ?, spesialis = ?, no_hp = ?, alamat = ? WHERE id_dokter = ?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, dokter.getKodeDokter());
            pst.setString(2, dokter.getNamaDokter());
            pst.setString(3, dokter.getSpesialis());
            pst.setString(4, dokter.getNoHp());
            pst.setString(5, dokter.getAlamat());
            pst.setInt(6, dokter.getIdDokter());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error update dokter: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteDokter(int idDokter) {
        String sql = "DELETE FROM dokter WHERE id_dokter = ?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setInt(1, idDokter);

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error delete dokter: " + e.getMessage());
            return false;
        }
    }
}