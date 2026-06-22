package aplikasiklinik.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mariadb://localhost:3306/db_klinik";
        String user = "root";
        String pass = "";

        return DriverManager.getConnection(url, user, pass);
    }
}

