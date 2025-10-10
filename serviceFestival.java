package Service;

import Database.databaseFestival;
import Model.modelFestival;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class serviceFestival {

    // CREATE
    public void tambahFestival(modelFestival festival) {
        String sql = "INSERT INTO festival (namaFestival, asal, tanggalPelaksanaan, jenisFestival) VALUES (?, ?, ?, ?)";
        try (Connection conn = databaseFestival.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, festival.getNamaFestival());
            ps.setString(2, festival.getAsal());
            ps.setString(3, festival.getTanggalPelaksanaan());
            ps.setString(4, festival.getJenisFestival());
            ps.executeUpdate();
            System.out.println("Data festival berhasil ditambahkan!");
        } catch (Exception e) {
            System.out.println("Gagal menambah festival: " + e.getMessage());
        }
    }

    // READ
    public List<modelFestival> getAllFestival() {
        List<modelFestival> list = new ArrayList<>();
        String sql = "SELECT * FROM festival";
        try (Connection conn = databaseFestival.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new modelFestival(
                        rs.getInt("id"),
                        rs.getString("namaFestival"),
                        rs.getString("asal"),
                        rs.getString("tanggalPelaksanaan"),
                        rs.getString("jenisFestival")
                ));
            }
        } catch (Exception e) {
            System.out.println("Gagal membaca data: " + e.getMessage());
        }
        return list;
    }

    // UPDATE
    public void updateFestival(modelFestival festival) {
        String sql = "UPDATE festival SET namaFestival=?, asal=?, tanggalPelaksanaan=?, jenisFestival=? WHERE id=?";
        try (Connection conn = databaseFestival.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, festival.getNamaFestival());
            ps.setString(2, festival.getAsal());
            ps.setString(3, festival.getTanggalPelaksanaan());
            ps.setString(4, festival.getJenisFestival());
            ps.setInt(5, festival.getId());
            ps.executeUpdate();
            System.out.println("Data festival berhasil diperbarui!");
        } catch (Exception e) {
            System.out.println("Gagal memperbarui: " + e.getMessage());
        }
    }

    // DELETE
    public void hapusFestival(int id) {
        String sql = "DELETE FROM festival WHERE id=?";
        try (Connection conn = databaseFestival.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Data festival berhasil dihapus!");
        } catch (Exception e) {
            System.out.println("Gagal menghapus: " + e.getMessage());
        }
    }
}
