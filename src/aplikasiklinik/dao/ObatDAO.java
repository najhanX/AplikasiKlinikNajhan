package aplikasiklinik.dao;

import aplikasiklinik.config.Koneksi;
import aplikasiklinik.model.Obat;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ObatDAO {

    public List<Obat> getAllObat() {
        List<Obat> list = new ArrayList<>();

        String sql = "SELECT * FROM obat ORDER BY id_obat DESC";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery()
        ) {
            while (rs.next()) {
                Obat obat = new Obat();

                obat.setIdObat(rs.getInt("id_obat"));
                obat.setKodeObat(rs.getString("kode_obat"));
                obat.setNamaObat(rs.getString("nama_obat"));
                obat.setJenisObat(rs.getString("jenis_obat"));
                obat.setStok(rs.getInt("stok"));
                obat.setHarga(rs.getDouble("harga"));

                list.add(obat);
            }

        } catch (Exception e) {
            System.out.println("Error get data obat: " + e.getMessage());
        }

        return list;
    }

    public boolean insertObat(Obat obat) {
        String sql = "INSERT INTO obat (kode_obat, nama_obat, jenis_obat, stok, harga) VALUES (?, ?, ?, ?, ?)";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, obat.getKodeObat());
            pst.setString(2, obat.getNamaObat());
            pst.setString(3, obat.getJenisObat());
            pst.setInt(4, obat.getStok());
            pst.setDouble(5, obat.getHarga());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error insert obat: " + e.getMessage());
            return false;
        }
    }

    public boolean updateObat(Obat obat) {
        String sql = "UPDATE obat SET kode_obat=?, nama_obat=?, jenis_obat=?, stok=?, harga=? WHERE id_obat=?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setString(1, obat.getKodeObat());
            pst.setString(2, obat.getNamaObat());
            pst.setString(3, obat.getJenisObat());
            pst.setInt(4, obat.getStok());
            pst.setDouble(5, obat.getHarga());
            pst.setInt(6, obat.getIdObat());

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error update obat: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteObat(int idObat) {
        String sql = "DELETE FROM obat WHERE id_obat=?";

        try (
            Connection conn = Koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)
        ) {
            pst.setInt(1, idObat);

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error delete obat: " + e.getMessage());
            return false;
        }
    }
}