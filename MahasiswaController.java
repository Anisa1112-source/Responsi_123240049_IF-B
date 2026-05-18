package controller;

import database.DatabaseConnection;
import model.Mahasiswa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaController {

    private Connection conn;

    public MahasiswaController() {
        this.conn = DatabaseConnection.getConnection();
    }

    // ─── READ ALL ────────────────────────────────────────────────────────────
    public List<Mahasiswa> getAllMahasiswa() {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa ORDER BY id";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Mahasiswa(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nim"),
                    rs.getString("angkatan")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error getAllMahasiswa: " + e.getMessage());
        }
        return list;
    }

    // ─── SEARCH ──────────────────────────────────────────────────────────────
    public List<Mahasiswa> searchMahasiswa(String keyword) {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa WHERE nama LIKE ? OR nim LIKE ? ORDER BY id";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Mahasiswa(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("nim"),
                    rs.getString("angkatan")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error searchMahasiswa: " + e.getMessage());
        }
        return list;
    }

    // ─── CREATE ──────────────────────────────────────────────────────────────
    public boolean addMahasiswa(Mahasiswa m) {
        String sql = "INSERT INTO mahasiswa (nama, nim, angkatan) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNama());
            ps.setString(2, m.getNim());
            ps.setString(3, m.getAngkatan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error addMahasiswa: " + e.getMessage());
            return false;
        }
    }

    // ─── UPDATE ──────────────────────────────────────────────────────────────
    public boolean updateMahasiswa(Mahasiswa m) {
        String sql = "UPDATE mahasiswa SET nama=?, nim=?, angkatan=? WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNama());
            ps.setString(2, m.getNim());
            ps.setString(3, m.getAngkatan());
            ps.setInt(4, m.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updateMahasiswa: " + e.getMessage());
            return false;
        }
    }

    // ─── DELETE ──────────────────────────────────────────────────────────────
    public boolean deleteMahasiswa(int id) {
        String sql = "DELETE FROM mahasiswa WHERE id=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleteMahasiswa: " + e.getMessage());
            return false;
        }
    }
}