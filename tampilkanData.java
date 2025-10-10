package Database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class tampilkanData {
    public static void tampilkanSemua() {
        try (Connection conn = databaseFestival.getConnection();
             Statement stmt = conn.createStatement()) {

            String sql = "SELECT * FROM festival";
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("+----+---------------------------+------------------+------------------+-----------------------+");
            System.out.printf("| %-2s | %-25s | %-16s | %-16s | %-21s |\n",
                    "ID", "Nama Festival", "Asal", "Tanggal", "Jenis Festival");
            System.out.println("+----+---------------------------+------------------+------------------+-----------------------+");

            while (rs.next()) {
                System.out.printf("| %-2d | %-25s | %-16s | %-16s | %-21s |\n",
                        rs.getInt("id"),
                        rs.getString("namaFestival"),
                        rs.getString("asal"),
                        rs.getString("tanggalPelaksanaan"),
                        rs.getString("jenisFestival"));
            }
            
            System.out.println("+----+---------------------------+------------------+------------------+-----------------------+");

        } catch (Exception e) {
            System.out.println("Gagal menampilkan data: " + e.getMessage());
        }
    }
}
