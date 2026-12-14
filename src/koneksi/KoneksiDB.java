package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDB {

    private static Connection koneksi;

    // Nama database HARUS sama dengan yang ada di MySQL
    private static final String DB = "db_apotek";

    public static Connection getKoneksi() {
        try {
            if (koneksi == null || koneksi.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = "jdbc:mysql://localhost:3306/" + DB
                        + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
                String user = "root";
                String password = ""; // isi jika MySQL menggunakan password
                koneksi = DriverManager.getConnection(url, user, password);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Driver MySQL JDBC tidak ditemukan: " + e.getMessage(),
                    "Error Driver", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Koneksi database gagal: " + e.getMessage()
                    + "\n\nPastikan MySQL aktif dan database " + DB + " sudah di-import.",
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
        }
        return koneksi;
    }
}